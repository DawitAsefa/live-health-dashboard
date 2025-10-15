let socket = new SockJS('/ws');
let stompClient = Stomp.over(socket);

stompClient.connect({}, function (frame) {
    stompClient.subscribe('/topic/health', function (message) {
        const services = JSON.parse(message.body);
        services.forEach(service => {
            const rowId = service.name.replaceAll(" ", "");
            const row = document.getElementById(rowId);
            if (row) {
                row.cells[1].innerText = service.up ? 'UP' : 'DOWN';
                row.cells[2].innerText = service.lastChecked.replace("T", " ");
                row.cells[1].style.color = service.up ? 'green' : 'red';
            }
        });
    });
});
