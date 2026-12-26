
    function userProfileData(){
        $.ajax({
            url: "/profileData",
            type: "GET",
            success: function(data){

                let user = data.users;

                $("#fullName, #fullNameAi").text(user.fullName);
                $("#userName").text(user.userName);

                $("#role, #roleAi").text(user.role);

                $("#accountStatus, #accountStatusAi")
                    .text(user.ac_status ? "Active" : "Inactive");

                $("#dobAi").text(user.dob);
                $("#countryAi").text(user.country);
                $("#joinDateAi").text(user.join_date);
                $("#emailAi").text(user.email);
            }
        })
    }