<img width="851" height="315" alt="Pub Town (2)" src="https://github.com/user-attachments/assets/54ede91c-1457-4380-9fd4-ed6d0a1fd130" />
<h1>Pub Town</h1>

<p>Pub Town is a mobile app that aims to spotlight popular pubs within Halifax, Nova Scotia. It features 19 pubs as a nod to the legal drinking age in Canada. If you're looking to go to a pub, this is the app to help you decide.</p>

<h2>Features</h2>
<ol>
  <li>
    Map View: A map view that highlights 19 different pubs. Pubs can be clicked to view more information about the pub.
  </li>
  <li>
    Favorites: Favorite and Un-Favorite pubs you like and view them all on the favorites screen.
  </li>
  <li>
    Random Pub: Not sure which pub to go to? Go to the random screen to view information about a random pub in Halifax.
  </li>
  <li>
    Marker Screen: Select from a variety of markers to customize your experience on the map screen.
  </li>
</ol>

<p align="left">
  <!-- <img width="300" alt="Preview-ezgif com-video-to-gif-converter (2)" src="https://github.com/user-attachments/assets/8de22041-27ce-4104-8dc3-16c2b2502f44" />
  <img width="300" alt="Preview-ezgif com-video-to-gif-converter (3)" src="https://github.com/user-attachments/assets/d53ced7f-4388-4d57-9beb-16d0185464c7" /> -->
  <img width="250" alt="VideoProject16-ezgif com-video-to-gif-converter" src="https://github.com/user-attachments/assets/7b8b058e-2dae-4a8a-89b7-8155e1d5c9c9" />
  <img width="250" alt="VideoProject16-ezgif com-video-to-gif-converter (1)" src="https://github.com/user-attachments/assets/4c5ca126-8369-42a6-a47d-01a7c18869cc" />
  <img width="250" alt="VideoProject16-ezgif com-video-to-gif-converter (2)" src="https://github.com/user-attachments/assets/26683c39-12de-4b04-9969-ae02bf5c1c35" />
</p>

<h2>Tech Stack</h2>
<p>Kotlin, Jetpack Compose, Mapbox, SQLlite, Android Room</p>

<h2>Prerequisites</h2>
<p>This project requires a Mapbox public access token to function. To do so follow these next steps:</p>
<ol>
  <li>
    Sign in or create an account at https://www.mapbox.com/
  </li>
  <li>
    Open the Access Tokens page
  </li>
    <li>
    Copy your public access token or generate a new one
  </li>
</ol>

<p>After copying you access token, you can insert it into your project by creating a "developer-config.xml" file in your app's res/values folder</p>
<p>An example file path would be: PubTown\app\src\main\res\values\developer-config.xml</p>
<p>After creating you developer-config.xml file, insert the following code with your own public access token</p>

<pre><code>&lt;?xml version="1.0" encoding="utf-8"?&gt;
&lt;resources&gt;
    &lt;string name="mapbox_access_token"&gt;INSERT KEY HERE (SHOULD START WITH pk)&lt;/string&gt;
&lt;/resources&gt;
</code></pre>

<p>With your token now inserting into the file, you can now build and run your mapbox application.</p>
