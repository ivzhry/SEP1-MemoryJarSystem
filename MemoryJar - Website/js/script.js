const memoryTable = document.getElementById("memory-table");

if (memoryTable) {
    fetch("data/memories.json")
        .then(response => response.json())
        .then(data => {
            data.memories.forEach(memory => {
                showMemory(memory);
            });
        })
        .catch(error => {
            console.log("Error loading memories:", error);
        });
}


function createElement(parent, tag, text = "", className = "") {
    const element = document.createElement(tag);

    element.textContent = text;
    element.className = className;

    parent.appendChild(element);

    return element;
}


function showMemory(memory) {

    let type;
    let date;

    if (memory["class-type"] === "SingleDayMemory") {
        type = "Single Day Memory";
        date = formatDate(memory.date);
    } else {
        type = "Period Memory";
        date = formatDate(memory.startDate) + " - "
            + formatDate(memory.endDate);
    }

    const row = createElement(memoryTable, "tr", "", "memory-row");

    addCell(row, memory.title, "Title");
    addCell(row, type, "Type");
    addCell(row, memory.category.name, "Category");
    addCell(row, date, "Date");
    addCell(row, memory.description, "Description");

    const buttonCell = createElement(row, "td", "", "button-cell");

    const button = createElement(
        buttonCell, "button", "View Details", "details-button"
    );

    const detailsRow = createElement(
        memoryTable, "tr", "", "memory-details"
    );

    const detailsCell = createElement(detailsRow, "td");
    detailsCell.colSpan = 6;

    showDetails(detailsCell, memory);

    button.addEventListener("click", function () {

        if (detailsRow.classList.contains("open")) {
            detailsRow.classList.remove("open");
            button.textContent = "View Details";
        } else {
            detailsRow.classList.add("open");
            button.textContent = "Hide Details";
        }

    });
}



function showDetails(container, memory) {

    createElement(container, "h3", "Memory Details");

    const details = createElement(
        container, "div", "", "details-content"
    );

    let song = "Not added";
    let artist = "Not added";

    if (memory.song) {
        song = memory.song.title;
        artist = memory.song.artist;
    }

    let favourite = "No";

    if (memory.isFavorite) {
        favourite = "Yes";
    }

    addDetail(details, "Song", song);
    addDetail(details, "Location", memory.location);
    addDetail(details, "Artist", artist);
    addDetail(details, "People", memory.notesAboutPeople);
    addDetail(details, "Mood", memory.mood);
    addDetail(details, "Favourite", favourite);

    showPhotos(container, memory);

    if (memory["class-type"] === "PeriodMemory") {
        showAssociatedMemories(container, memory);
    }
}



function showPhotos(container, memory) {

    createElement(container, "h3", "Photos", "details-heading");

    const photos = createElement(
        container, "div", "", "memory-photos"
    );

    if (memory.photos) {
        memory.photos.forEach(photo => {

            const path = photo.fileName.replaceAll("\\", "/");

            if (/^photos\/[A-Za-z0-9._-]+\.(png|jpg|jpeg|gif)$/i.test(path)) {
                const image = createElement(photos, "img");

                image.src = path;
                image.alt = "Photo from " + memory.title;
            }
        });
    }

    if (photos.children.length === 0) {
        createElement(photos, "p", "No photos available");
    }
}


function showAssociatedMemories(container, memory) {

    createElement(
        container, "h3", "Associated Memories", "details-heading"
    );

    if (memory.singleDayMemories && memory.singleDayMemories.length > 0) {

        memory.singleDayMemories.forEach(singleMemory => {

            const card = createElement(
                container, "div", "", "associated-memory"
            );

            createElement(card, "h4", singleMemory.title);

            addDetail(card, "Date", formatDate(singleMemory.date));
            addDetail(card, "Description", singleMemory.description);

        });

    } else {
        createElement(container, "p", "No associated memories");
    }
}


function addCell(row, value, label) {

    const cell = createElement(row, "td", value);

    cell.setAttribute("data-label", label);
}


function addDetail(container, label, value) {

    const paragraph = createElement(container, "p");

    createElement(paragraph, "strong", label + ": ");

    paragraph.append(value || "Not added");
}


function formatDate(date) {

    if (!date) {
        return "Not added";
    }

    return date.day + "/" + date.month + "/" + date.year;
}