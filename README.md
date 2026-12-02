<h1>Pub Town</h1>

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

<p>After copying you access token, you can insert it into your project by creating a "developer-config.xml" file</p>
<p>After creating you developer-config.xml file, insert the following code with your own public access token</p>

<pre><code>&lt;?xml version="1.0" encoding="utf-8"?&gt;
&lt;resources&gt;
    &lt;string name="mapbox_access_token"&gt;INSERT KEY HERE (SHOULD START WITH pk)&lt;/string&gt;
&lt;/resources&gt;
</code></pre>

<p>With your token now inserting into the file, should can now build and run your mapbox application.</p>
