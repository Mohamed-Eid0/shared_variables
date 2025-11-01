def call(String image, String tag) {
    bat "docker build -t ${image}:${tag} ."
}

