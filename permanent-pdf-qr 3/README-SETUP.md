# Le Curry Royal public menu QR

When a visitor scans the QR, `/welcome` shows the French animated welcome card for about one second, slides it up, and reveals your Drive PDF in the embedded viewer. The menu and welcome page are public; customers do not need Google Drive or an account.

## Deploy for customer phones

A phone cannot open a QR URL that contains `localhost`. The app must first run on a public HTTPS host. This project includes a Java 26 Dockerfile and a `render.yaml` deployment blueprint.

1. Put this project in a GitHub repository.
2. In Render, create a new Blueprint and select that repository; Render will use `render.yaml` to build and launch the Docker app.
3. Wait for deployment and copy the service's public HTTPS URL.
4. Open `https://YOUR-SERVICE.onrender.com/api/qr/menu.png?download` to download the customer QR. The QR points to the French welcome animation, then the Drive PDF. The app uses the public forwarded host automatically.
5. Scan it with a phone using mobile data to confirm it works outside your computer's Wi-Fi before printing.

Do not print a QR generated from `http://localhost:8080`; that address only exists on the computer running the app. The public QR will continue working across menu updates as long as the service URL stays the same.

## Run locally in Eclipse

Use Java 26 and Maven 3.6.3 or newer. Import the extracted folder using **File → Import → Maven → Existing Maven Projects**, wait for dependency downloads, then run `src/main/java/com/permanent/qr/QrApplication.java` as a Java Application. Visit `http://localhost:8080/welcome` to preview. Its local QR is only for testing on that computer/network.

To change the Drive PDF, update the file ID in `MenuController.java` and ensure the replacement is shared as **Anyone with the link — Viewer**.
