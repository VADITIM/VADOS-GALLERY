# Releases

What changed in each feature version. Planned work is in `.claude/docs/roadmap.md`. Patch versions (x.x.1, x.x.2 …) are fixes and small adjustments; they are folded into the feature version they belong to. `RELEASE_NOTES.md` holds only the text of the latest release.

## 1.6: thrown into the trash (1.6.0)

- **1.6.4:** the app answers `GET_CONTENT` and `PICK` for images; a photo tapped in that mode goes back to the asking app with a read grant (`MainActivity.returnPicked`), which is how the VADOS Bubble launcher picks its wallpaper.
- **1.6.3:** the app icon (`design/app-icon/icon.svg`) sits on the V/AS squircle, #181818 ground and #3a3a3a hairline, instead of the square gradient ground.
- **1.6.2:** holding the Share button sends the photos straight to Blip, without the share sheet; a tap still opens the sheet (`MediaActions.shareToBlip`, `IconButton.onLongClick`).
- **1.6.1:** an album, location or private group emptied while open closes itself, back to the list it was opened from (`LibraryNavigation.leaveEmptiedFolder`, in `LibraryEffects`); a folder only closes once it has been seen with photos, so a new empty group still opens.
- **Trash throw:** a confirmed delete throws its photos into the trash button (`TrashThrow` in `:core:ui`): a copy of each flies from its tile or from the open photo (`trashSource`) on a short arc to the button (`trashTarget`), shrinking and fading into it, and the button swells; the originals hide meanwhile and the delete runs once they are in (`Motion.TRASH_THROW_MS`). Grid selections, the viewer and Duplicates all use it.

## 1.5: name colours (1.5.0)

- **1.5.4:** share/PDF, Confirm and undo are one pill (`SelectionSendBar` with `SendFace`): its own Confirm or PDF hands it over to that change's undo offer (`LibrarySelection.handOver`, `Motion.UNDO_HANDOVER_MS`), which it holds in place while the lone `UndoPill` stays hidden; the undo text and button are shared as `UndoContent`.
- **1.5.3:** the share and PDF pill keeps its own width and takes only the nav's height; Confirm is now the pill itself, its buttons popping out while it fills red and its width follows to the label.
- **1.5.2:** the share and PDF pill is sized to the nav (`BarMetrics`), and a delete waiting on Confirm turns that pill into the Confirm button (`SelectionSendBar`, `ConfirmLabel`) instead of stacking a third pill; the lone `ConfirmPill` stays for trash, covers and the viewer.
- **1.5.1:** a group opened or closed by a tap flags itself as moving in the same frame (`AlbumsScreen`, `GroupRow`), so the rows under it follow its height instead of gliding after it and landing a second time. Share and PDF of a photo selection moved into their own pill above the actions' bar (`SelectionSendBar`); PDF has a new icon.
- **Name colour:** the rename sheet of an album, a Favorites album or a private group carries a colour wheel (hue around 360 degrees, saturation from the centre). The colour is kept when the name is confirmed, follows the item through a rename, and tints its name on the cover. `ColorWheel`, `NameColors`.

## 1.4: photos to PDF (1.4.0)

- **PDF:** the selection bar of every photo grid has a PDF button that makes the selected photos into one PDF, a page each in the shape of its photo, saved to Documents with undo. Videos in the selection are left out. `MediaEditor.pdf`, `MediaActions.toPdf`.

## 1.3: duplicates and Private's trash (1.3.0 – 1.3.5)

- **Duplicates:** Settings → General → Find duplicates scans every photo and groups copies of the same picture by their pixels, whatever their names, sizes, dates or compression. Exact, Close and Loose set how alike they must be; the best copy of each set is kept and the rest are marked, deleted to the trash after Confirm. Its own feature module (`feature/duplicates`); the matching (`ImagePrint.kt`) is plain Kotlin, tested on a desktop against real photos.
- **Private:** Find duplicates inside Private searches only the private photos, with its prints kept in the private folder.
- **Private's trash:** private photos deleted anywhere (viewer, selection, review, duplicates, a whole album) go to a trash of Private's own for 30 days, with undo, restore (to their album or another) and delete forever, like the ordinary trash.
- **Polish:** the held timeline month steps out and widens into its full name; unliking drains the heart; review's Done in the accent; no turned thumbnails while scrolling; an album in an open group is carried at once by a drag; carried covers' labels cast a shadow. Exact duplicates no longer take near-identical shots; the strictness track slides smoothly; Private's trash tile is centred; both trashes can be ordered by the day each photo was deleted; a tap outside the covers ends rearranging.

## 1.2: drawing, dragging and a new settings panel (1.2.0 – 1.2.4)

- **Crop screen:** drawing and rotate.
- **Rearranging:** drag to rearrange covers, a long press picks a cover up, a long press on the background starts rearranging.
- **Albums into groups:** drag albums into groups, out of groups and between groups; hovering over a group opens it, releasing glides the cover into place.
- **Settings:** redesigned as cards with one spacing, full-height swipeable tabs, last backup time, and a panel that grows out of its button (the gear spins away, content rises in).

## 1.1: polish and structure (1.0.1 – 1.1.56)

Mostly refinement of what 1.0 introduced, plus the crop upgrade and the code split.

- **Crop:** its own violet, zoom, nav-style ratios, animated way in, undo and redo with history, trim arrows and per-frame seeking.
- **Folder label:** shown above the nav or in a top pill (Top / Bottom choice), types in and resizes smoothly.
- **Viewer opening and closing:** the library's bar changes into the open photo's buttons like a selection does, with one nav pill that frosts over the photo; swipe down seeks that change back with the finger. Viewer date pill widens from a circle and types in.
- **Timeline:** held timeline grows its labels, its end reaches the grid's end, and gliding to the newest photos is continuous.
- **Selection:** top and bottom bars pop on selection, one bottom pill that changes width, Remove from group in the album selection bar.
- **Groups:** shut groups show three stacked cards, the name is cut from the left as the group opens, and the arrow follows the finger when swiping a group open.
- **Private:** underlines its own sections, groups read as albums, Unlock in their menu, Today's selection switch.
- **Settings:** day stamps, headers and layout combined, own cover columns and headers per album, defaults match the reference screens.
- **Favourite heart:** pops and throws dots and sparkles when turned on.
- **Code:** app split into core and feature modules, settings split into display and album-arrangement stores, library broken into state holders and per-area composables.

## 1.0: the base gallery (v0.1 – v0.130)

Everything up to 1.0 is the basic feature set of a gallery app, built natively in Compose.

- **Browsing:** Recent grid with month headers, pinch to change columns, rounded tiles, sharp thumbnails once scrolling stops, a timeline along the right edge (years at rest, months while sliding), Weeks / Months / Years / Days layouts.
- **Viewer:** opens out of its tile and closes into the tile it ends on, pinch and double-tap zoom, video playback with a scrubbing timeline, forward and backward hold-to-play, sound toggle, swipe down to close, swipe up for details, HDR, rotation.
- **Albums:** create, rename (display name only), delete, set cover, rearrange by drag, 1–4 columns, hide from Recent, grouped albums shown as stacks that open into rows.
- **Private:** fingerprint-locked groups, private Recent and Favorites, move albums in and out.
- **Favorites:** red hearts, favorites-only filter, multiple Favorites albums.
- **Locations:** photo places read from the images and grouped by city.
- **Trash:** restore (as was or into an album), days left per item, delete forever, Samsung Gallery's trash included.
- **Editing:** crop photos, crop and trim videos, save a video frame as a photo, always saved as a copy.
- **Review mode:** swipe through a folder newest first, mark photos, delete at the end, progress kept per folder.
- **Other:** motion photos (hold to play), stacks of similar shots, Today's selection, undo for delete and move, a Confirm pill for every delete, haptics on every action, glass blur over floating UI, settings sheet (per-view grid and album settings), backup and restore of settings, covers and progress, launcher icon, signed releases.
