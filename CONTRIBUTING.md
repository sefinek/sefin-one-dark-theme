# Contributing

## Validate the themes

With Node.js and JDK 21 installed, run the following command from the repository root.

```bash
npm test
```

The checks validate theme JSON, editor scheme XML, plugin registrations, and generated Vivid variants. They run without installing npm packages or launching an IDE.

Edit the base themes and their editor schemes in `src/main/resources`. Regenerate the Vivid variants with `npm run generate:vivid`, then run `npm test` again.

## Build the plugin
You can build the plugin with:
```bash
./gradlew buildPlugin
```
or with npm, if you have Node.js installed:
```bash
npm run build
```

## Running and testing
You can test the plugin with the command below. It starts a sandbox IDE with the plugin loaded.
```bash
./gradlew runIde
```
or with npm:
```bash
npm run ide
```

You can also verify the plugin with:
```bash
./gradlew verifyPlugin
```
or with npm:
```bash
npm run verify
```
