    $("#loginUser").on("click", function(){

        let date = new Date().toISOString().slice(0,19);

        let data = {
            email : $("#email").val().trim(),
            password : $("#password").val().trim(),
            loginDate : date
        }

        $.ajax({
            url :  "/loginUser",
            type: "POST",
            contentType : "application/json",
            data:JSON.stringify(data),
            success: function(data){
              $.ajax({
                url: "/profile",
                type: "GET",
                success: function (page){
                    $("body").html(page);
                    userProfileData();
                    history.pushState(null,"","/profile");
                }
              })
            },
        })
    })