// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What a session may do with each channel, and why not: the viewer shows a control only for <code>
 * allowed</code>, and says why otherwise.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChannelsSummary {
    @JsonProperty("audio")
    private AudioChannelSummary audio;

    @JsonProperty("clipboard")
    private ClipboardChannelSummary clipboard;

    @JsonProperty("display")
    private DisplayChannelSummary display;

    @JsonProperty("drive")
    private DriveChannelSummary drive;

    @JsonProperty("file")
    private FileChannelSummary file;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChannelsSummary() {}

    private ChannelsSummary(Builder builder) {
        this.audio = builder.audio;
        this.clipboard = builder.clipboard;
        this.display = builder.display;
        this.drive = builder.drive;
        this.file = builder.file;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChannelsSummary}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.audio = audio;
        builder.clipboard = clipboard;
        builder.display = display;
        builder.drive = drive;
        builder.file = file;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code audio} property.
     *
     * @return the value, never null
     */
    public AudioChannelSummary audio() {
        return Utils.required(audio, "audio");
    }

    /**
     * The {@code clipboard} property.
     *
     * @return the value, never null
     */
    public ClipboardChannelSummary clipboard() {
        return Utils.required(clipboard, "clipboard");
    }

    /**
     * The {@code display} property.
     *
     * @return the value, never null
     */
    public DisplayChannelSummary display() {
        return Utils.required(display, "display");
    }

    /**
     * The {@code drive} property.
     *
     * @return the value, never null
     */
    public DriveChannelSummary drive() {
        return Utils.required(drive, "drive");
    }

    /**
     * The {@code file} property.
     *
     * @return the value, never null
     */
    public FileChannelSummary file() {
        return Utils.required(file, "file");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ChannelsSummary that = (ChannelsSummary) o;
        return Objects.equals(audio, that.audio)
                && Objects.equals(clipboard, that.clipboard)
                && Objects.equals(display, that.display)
                && Objects.equals(drive, that.drive)
                && Objects.equals(file, that.file)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(audio, clipboard, display, drive, file, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChannelsSummary{"
                + "audio="
                + audio
                + ", clipboard="
                + clipboard
                + ", display="
                + display
                + ", drive="
                + drive
                + ", file="
                + file
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChannelsSummary}. */
    public static final class Builder {
        private AudioChannelSummary audio;
        private ClipboardChannelSummary clipboard;
        private DisplayChannelSummary display;
        private DriveChannelSummary drive;
        private FileChannelSummary file;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code audio} property.
         *
         * @param audio the value
         * @return this builder
         */
        public Builder audio(AudioChannelSummary audio) {
            this.audio = audio;
            return this;
        }

        /**
         * The {@code clipboard} property.
         *
         * @param clipboard the value
         * @return this builder
         */
        public Builder clipboard(ClipboardChannelSummary clipboard) {
            this.clipboard = clipboard;
            return this;
        }

        /**
         * The {@code display} property.
         *
         * @param display the value
         * @return this builder
         */
        public Builder display(DisplayChannelSummary display) {
            this.display = display;
            return this;
        }

        /**
         * The {@code drive} property.
         *
         * @param drive the value
         * @return this builder
         */
        public Builder drive(DriveChannelSummary drive) {
            this.drive = drive;
            return this;
        }

        /**
         * The {@code file} property.
         *
         * @param file the value
         * @return this builder
         */
        public Builder file(FileChannelSummary file) {
            this.file = file;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code ChannelsSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChannelsSummary build() {
            Utils.checkRequired(audio, "audio");
            Utils.checkRequired(clipboard, "clipboard");
            Utils.checkRequired(display, "display");
            Utils.checkRequired(drive, "drive");
            Utils.checkRequired(file, "file");
            return new ChannelsSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChannelsSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChannelsSummary fromJson(String json) {
        return Utils.parse(json, ChannelsSummary.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
