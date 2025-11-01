def call(String image, String tag) {
    bat "docker push ${image}:${tag}"
}
