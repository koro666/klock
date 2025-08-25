.PHONY: build rebuild touch icons

build: icons

rebuild: touch icons

touch:
	touch *.svg

icons: \
	../src/main/res/drawable-ldpi/icon.png \
	../src/main/res/drawable-mdpi/icon.png \
	../src/main/res/drawable-hdpi/icon.png \
	../src/main/res/drawable-xhdpi/icon.png \
	../src/main/res/drawable-xxhdpi/icon.png \
	../src/main/res/drawable-xxxhdpi/icon.png \
	../src/main/res/drawable-mdpi/banner.png \
	../src/main/res/drawable-hdpi/banner.png \
	../src/main/res/drawable-xhdpi/banner.png \
	../src/main/res/drawable-xxhdpi/banner.png \
	../src/main/res/drawable-xxxhdpi/banner.png

%.png:

../src/main/res/drawable-ldpi/icon.png: icon.svg
	@mkdir -p $(dir $@)
	rsvg-convert -w 36 -h 36 $^ -o $@
	pngout -c6 -k0 -q -force $@

../src/main/res/drawable-mdpi/icon.png: icon.svg
	@mkdir -p $(dir $@)
	rsvg-convert -w 48 -h 48 $^ -o $@
	pngout -c6 -k0 -q -force $@

../src/main/res/drawable-hdpi/icon.png: icon.svg
	@mkdir -p $(dir $@)
	rsvg-convert -w 72 -h 72 $^ -o $@
	pngout -c6 -k0 -q -force $@

../src/main/res/drawable-xhdpi/icon.png: icon.svg
	@mkdir -p $(dir $@)
	rsvg-convert -w 96 -h 96 $^ -o $@
	pngout -c6 -k0 -q -force $@

../src/main/res/drawable-xxhdpi/icon.png: icon.svg
	@mkdir -p $(dir $@)
	rsvg-convert -w 144 -h 144 $^ -o $@
	pngout -c6 -k0 -q -force $@

../src/main/res/drawable-xxxhdpi/icon.png: icon.svg
	@mkdir -p $(dir $@)
	rsvg-convert -w 192 -h 192 $^ -o $@
	pngout -c6 -k0 -q -force $@

../src/main/res/drawable-mdpi/banner.png: banner.svg
	@mkdir -p $(dir $@)
	rsvg-convert -w 160 -h 90 $^ -o $@
	pngout -c2 -k0 -q -force $@

../src/main/res/drawable-hdpi/banner.png: banner.svg
	@mkdir -p $(dir $@)
	rsvg-convert -w 240 -h 135 $^ -o $@
	pngout -c2 -k0 -q -force $@

../src/main/res/drawable-xhdpi/banner.png: banner.svg
	@mkdir -p $(dir $@)
	rsvg-convert -w 320 -h 180 $^ -o $@
	pngout -c2 -k0 -q -force $@

../src/main/res/drawable-xxhdpi/banner.png: banner.svg
	@mkdir -p $(dir $@)
	rsvg-convert -w 480 -h 270 $^ -o $@
	pngout -c2 -k0 -q -force $@

../src/main/res/drawable-xxxhdpi/banner.png: banner.svg
	@mkdir -p $(dir $@)
	rsvg-convert -w 640 -h 360 $^ -o $@
	pngout -c2 -k0 -q -force $@
