def call(String fromemail,String toemail){
  emailext(
        from:"${fromemail}",
        subject:"Build Successful",
        body: "Good News: Your build was successful! ",
        to:"${toemail}"
    )
}
