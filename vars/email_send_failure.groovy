def call(String fromemail,String toemail){
  emailext(
        from:"${fromemail}",
        subject:"Build Failure",
        body: "Bad News: Your build failed! ",
        to:"${toemail}"
    )
}
