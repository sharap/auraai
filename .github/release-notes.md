The phone and the desktop now share one release, and they finally share what they know: listening
history, playlists, the playlist of the day and the analysis itself travel between them. Still no
account, no server and no telemetry — the two devices talk to each other and to nobody else.

## New

- **Sync between the phone and the desktop.** Listening history, favourites and playlists, the
  playlist of the day and the analysed vectors go both ways, so the wave and the daily mix know
  everything you listened to on either device, and a library analysed on one does not have to be
  analysed again on the other. Music files and model weights do not travel — Syncthing already
  moves music better than we would. Two ways to carry it, both under Settings → Sync:
  - *Straight over the network.* The apps find each other on the local network and talk directly,
    with no other program involved. On a computer with a firewall open TCP 54333 and UDP 54334, or
    type the phone's address into the desktop's settings — only one side has to be able to dial.
  - *Through a shared folder*, the one Syncthing keeps in step on both devices.

  Either way, set the same phrase on both devices. What they exchange is sealed with it, and the
  phrase itself is kept in the phone's keystore and in the desktop's Secret Service, not in the
  apps' settings.
- **Analysis listens to three windows instead of one.** A single ten-second excerpt described the
  moment it happened to land on rather than the track; three, averaged, describe the track. Smart
  albums are a little cleaner for it and search by description a little more accurate. The cost is
  that analysis takes about twice as long.
- **The desktop gets the wave and Russian search**, the same ones the phone has had since 1.1.0,
  built from the same code.
- **An rpm package for Fedora and its relatives**, next to the deb. Both now install into `/usr`,
  so the player starts from the menu or as `aimusic` from a terminal.

## Changed

- **Both devices re-analyse the library once after updating.** The vectors from one window are not
  comparable with the vectors from three, so the old ones are thrown away on first start. On a
  four-thousand-track library that is under an hour on a desktop and several hours in the
  background on a phone. If you have both, let the desktop finish first and then sync: the phone
  takes the desktop's vectors and only analyses what the desktop does not have.
- **A file that cannot be decoded is no longer stored as a vector of zeros.** It is recorded as
  unreadable and looked at again once the file changes — a download finished, say — instead of
  passing for analysed and quietly never turning up anywhere.
- **The phone decodes for analysis with the same code as the desktop**, for mp3, flac, wav and m4a
  alike. That is what makes a vector from one device valid on the other.
- **Analysis gives way while the devices are syncing**, instead of computing vectors the other device is already
  handing over.

## Files

Phone: pick `arm64-v8a` for any phone of the last ten years, `armeabi-v7a` for an older 32-bit
one, or `universal` if you are not sure. All three download the CLAP weights (~390 MB) on first
use; `universal-with-models` carries them inside, together with the Russian encoder. Weights
already downloaded stay where they are.

Desktop, x86-64 Linux:

```
sudo apt install ./aimusic_1.2.0_amd64.deb        # Debian, Ubuntu
sudo dnf install ./aimusic-1.2.0-1.x86_64.rpm     # Fedora
```

The package pulls in libVLC and ffmpeg. The CLAP weights are not in it: Settings → AI Models →
Download, once. Everything the desktop keeps lives in `~/.aimusic/`.

Check any download with `sha256sum -c SHA256SUMS`.

---

# По-русски

Телефон и десктоп теперь выходят одним релизом и наконец делятся тем, что знают: история
прослушиваний, плейлисты, плейлист дня и сам анализ ездят между ними. По-прежнему без учётной
записи, без сервера и без телеметрии: два устройства разговаривают друг с другом и больше ни с кем.

## Появилось

- **Синхронизация телефона и десктопа.** История прослушиваний, избранное и плейлисты, плейлист дня
  и посчитанные векторы ездят в обе стороны. Волна и плейлист дня знают всё, что вы слушали на
  любом из устройств, а фонотеку, посчитанную на одном, не нужно считать заново на другом. Сами
  музыкальные файлы и веса моделей не ездят: музыку Syncthing возит лучше, чем возили бы мы. Два
  способа, оба в настройках синхронизации («Синхронизация» на телефоне, Settings → Sync на десктопе):
  - *Напрямую по сети.* Приложения находят друг друга в локальной сети и говорят напрямую, без
    посредников. На компьютере с файрволом откройте TCP 54333 и UDP 54334 или впишите адрес
    телефона в настройках десктопа: дозваниваться достаточно одной стороне.
  - *Через общую папку*, которую Syncthing держит одинаковой на обоих устройствах.

  В обоих случаях задайте на обоих устройствах одну и ту же фразу. Всё, чем они обмениваются,
  запечатано ею, а сама фраза хранится в хранилище ключей телефона и в Secret Service десктопа, а
  не в настройках приложений.
- **Анализ слушает три окна вместо одного.** Один десятисекундный отрывок описывал тот момент, на
  который попал, а не трек целиком; три, усреднённые, описывают трек. Умные альбомы от этого
  немного чище, а поиск по описанию немного точнее. Цена: анализ идёт примерно вдвое дольше.
- **На десктопе появились волна и поиск по-русски** — те же, что на телефоне с 1.1.0, и из того же
  кода.
- **Пакет rpm для Fedora и родственных систем**, рядом с deb. Оба теперь ставятся в `/usr`, так
  что плеер запускается из меню или командой `aimusic`.

## Изменилось

- **После обновления оба устройства один раз пересчитают фонотеку.** Векторы по одному окну
  несравнимы с векторами по трём, поэтому старые выбрасываются при первом запуске. На фонотеке в
  четыре тысячи треков это меньше часа на десктопе и несколько часов в фоне на телефоне. Если у вас
  оба, дайте сначала досчитать десктопу, а потом синхронизируйте: телефон возьмёт его векторы и
  досчитает только то, чего у десктопа нет.
- **Файл, который не удаётся декодировать, больше не записывается вектором из нулей.** Он
  помечается как нечитаемый и проверяется снова, когда файл изменится (например, докачается), а не
  числится посчитанным, тихо пропадая из всех подборок.
- **Телефон декодирует для анализа тем же кодом, что и десктоп**, — для mp3, flac, wav и m4a.
  Поэтому вектор с одного устройства годится на другом.
- **Анализ уступает дорогу синхронизации**, а не считает векторы, которые другое устройство как
  раз присылает.

## Файлы

Телефон: `arm64-v8a` подойдёт любому телефону последних десяти лет, `armeabi-v7a` — старому
32-битному, `universal` — если не уверены. Все три скачивают веса CLAP (~390 МБ) при первом
запуске; `universal-with-models` несёт их внутри вместе с русским энкодером. Уже скачанные веса
останутся на месте.

Десктоп, Linux x86-64:

```
sudo apt install ./aimusic_1.2.0_amd64.deb        # Debian, Ubuntu
sudo dnf install ./aimusic-1.2.0-1.x86_64.rpm     # Fedora
```

Пакет сам подтянет libVLC и ffmpeg. Весов CLAP в нём нет: Settings → AI Models → Download, один раз. Всё, что хранит десктоп, лежит в `~/.aimusic/`.

Любой файл можно проверить командой `sha256sum -c SHA256SUMS`.
