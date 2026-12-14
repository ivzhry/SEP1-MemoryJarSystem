package view;

import javafx.scene.image.Image;
import javafx.stage.FileChooser;
import javafx.stage.Window;
import model.Photo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

/** Copies selected pictures into the shared photos folder. */
public final class PhotoFiles
{
    private final Path websiteFolder = Path.of(
            "/Users/oksanazhurybida/Desktop/SEP1-MemoryJarSystem/MemoryJar - Website");

    public PhotoFiles() {}

    public Photo chooseAndCopy(Window owner)
    {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose a photo");

        chooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter(
                "Images", "*.png", "*.jpg", "*.jpeg", "*.gif"
            )
        );

        File source = chooser.showOpenDialog(owner);

        if (source == null) return null;

        Image check = new Image(source.toURI().toString(), false);

        if (check.isError())
        {
            throw new IllegalArgumentException(
                "The selected file is not a readable image."
            );
        }

        try
        {
            Path folder = websiteFolder.resolve("photos");

            Files.createDirectories(folder);

            String original = source.getName()
                .replaceAll("[^A-Za-z0-9._-]", "_");

            Path destination = folder.resolve(
                UUID.randomUUID() + "-" + original
            );

            Files.copy(source.toPath(), destination);

            return new Photo("photos/" + destination.getFileName());
        }
        catch (IOException exception)
        {
            throw new IllegalStateException(
                "Could not copy the photo", exception
            );
        }
    }

    public Image load(Photo photo)
    {
        if (photo == null) return null;

        Path path = websiteFolder.resolve(photo.getFileName());

        if (!Files.isRegularFile(path)) return null;

        Image image = new Image(path.toUri().toString(), false);

        return image.isError() ? null : image;
    }
}