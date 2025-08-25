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
	../src/main/res/drawable-xxxhdpi/icon.png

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
