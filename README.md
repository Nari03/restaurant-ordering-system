# Lab03-Hunter-Group04-A1

Note: The admin has all the same permissions that the user does and other extra permissions

To start the program: 
We enter at the command line and use the following gradle commands:

gradle clean\
gradle build\
gradle run

note: (in the main menu, we can press q to exit the program.)

When the program starts running and asking for user input,
the program asks if the customer to login as a guest or not.

If they say yes:\
&ensp; &ensp; -> It greets the guest as "Hello user!" and asks if them if they want to do operation 1 or 2 (the operations are given in more detail below)\
If they say no:\
&ensp; &ensp; -> It asks the customer to enter their login credentials to authenticate and allow them to browse on the website with their personal details. It asks the customer/admin for their username and password.

The followng is the general structure of how the program works:

If you are a user:\
There is an "opening screen" for a user as options\
&ensp; &ensp; -> While the user wants to 1) view menu and order an item or 2) view order history:\
&ensp; &ensp; &ensp; &ensp; -> If they want to view the menu and order an item:\
&ensp; &ensp; &ensp; &ensp; &ensp; &ensp; Ask the user if they want to add an item\
&ensp; &ensp; &ensp; &ensp;  While user wants to add an item:\
&ensp; &ensp; &ensp; &ensp;  -> If the user wants to add an item:\
&ensp; &ensp; &ensp; &ensp; &ensp; &ensp; Ask what item they want to add\
&ensp; &ensp; &ensp; &ensp; &ensp; &ensp; Ask the quantity of the item they want to add\
&ensp; &ensp; &ensp; &ensp; &ensp; &ensp; Ask the user if they want to delete the item from their order or change the quantity of the existing items they have placed in the order\
&ensp; &ensp; When they say have no more items to add, thank them for completing their order\
&ensp; &ensp; This gets appended as an order to the order history

If you are an admin:\
&ensp; &ensp; -> Asked to login with their credentials\
&ensp; &ensp; -> While the admin wants to 1) view menu and order an item or 2) view order history:\
&ensp; &ensp; &ensp; &ensp; -> (follows the same steps as laid out if they are a user)\
&ensp; &ensp; -> Ask if they want to 3) add new menu items, 4) update exisiting items or 5) remove outdated items from the menu\
&ensp; &ensp; &ensp; &ensp; -> if they want to add new menu items:\
&ensp; &ensp; &ensp; &ensp; &ensp; &ensp; they admin is asked the name, category and description for this dish and it gets appended to the menu\
&ensp; &ensp; &ensp; &ensp; -> if they want to update existing menu items:\
&ensp; &ensp; &ensp; &ensp; &ensp; &ensp; the admin is asked which item they want to edit\
&ensp; &ensp; &ensp; &ensp; &ensp; &ensp; &ensp; &ensp; -> then they are asked if they want to update the name, price or description of the item and it gets updated accordingly\
&ensp; &ensp; &ensp; &ensp; -> if they want to remove outdated items from the menu\
&ensp; &ensp; &ensp; &ensp; &ensp; &ensp; the admin is asked which item they want to delete and it gets removed from the menu\
&ensp; &ensp; After this it asks, "What would you like to do? (enter q to quit the program): "\
&ensp; &ensp; &ensp; &ensp; -> if they press q:\
&ensp; &ensp; &ensp; &ensp; &ensp; &ensp; the program halts\
&ensp; &ensp; &ensp; &ensp; -> else:\
&ensp; &ensp; &ensp; &ensp; &ensp; &ensp; the admin options are diplayed again

Each operation is explained in more detail below:

1. View order history 

The "View Order History" feature allows users to access a comprehensive history of their previous orders. Users can retrieve details\ about past orders, including order date, items ordered, order status, and total cost. This feature is useful for tracking past\ purchases, reordering favorite items, and reviewing order details.

2. View menu + Make orders

The "View Menu + Make Orders" feature provides users with access to the ordering app's menu, enabling them to browse available items\
and place new orders. Users can view the items on the meu along with their prices. This feature is central to the app's purpose,\allowing users to select items, customize their orders, and proceed to checkout.

3. Add item to menu

The "Add Item to Menu" feature provides restaurant or business owners (admins) with the capability to expand their menu offerings by\ adding new items. This feature is particularly useful when introducing seasonal or special items to the menu.

4. Update menu item 

The "Update Menu Item" feature allows admins to modify existing menu items. This includes updating item names, descriptions, prices,\ and other relevant information. Admins can use this feature to make corrections, adjust prices, or reflect changes in item availability.

5. Remove menu item

The "Remove Menu Item" feature enables admins to remove items from the menu that are no longer available or relevant. This ensures\ that customers only see current and valid menu options, and seasonal or special items are removed.

