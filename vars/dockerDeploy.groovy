def call(String image, String tag) {
    bat """
    docker stop python-app || true
    docker rm python-app || true
    docker run -d -p 9000:8080 --name python-app ${image}:${tag}
    """
}
