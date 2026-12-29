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
import java.util.Optional;

/**
 * The body of <code>PATCH …/virtual-machines/{instance_id}/desktop/channels</code>: the channels to
 * turn off on this desktop, for good. <code>false</code> is the only value a member takes; at least
 * one member is needed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OptOutOfDesktopChannelsBody {
    @JsonProperty("clipboard")
    private Boolean clipboard;

    @JsonProperty("file_transfer")
    private Boolean fileTransfer;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OptOutOfDesktopChannelsBody() {}

    private OptOutOfDesktopChannelsBody(Builder builder) {
        this.clipboard = builder.clipboard;
        this.fileTransfer = builder.fileTransfer;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OptOutOfDesktopChannelsBody}.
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
        builder.clipboard = clipboard;
        builder.fileTransfer = fileTransfer;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>false</code>: no clipboard on this desktop, whatever the organization allows.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> clipboard() {
        return Optional.ofNullable(clipboard);
    }

    /**
     * <code>false</code>: no file transfer and no shared folder on this desktop, whatever the
     * organization allows.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> fileTransfer() {
        return Optional.ofNullable(fileTransfer);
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
        OptOutOfDesktopChannelsBody that = (OptOutOfDesktopChannelsBody) o;
        return Objects.equals(clipboard, that.clipboard)
                && Objects.equals(fileTransfer, that.fileTransfer)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clipboard, fileTransfer, additionalProperties);
    }

    @Override
    public String toString() {
        return "OptOutOfDesktopChannelsBody{"
                + "clipboard="
                + clipboard
                + ", fileTransfer="
                + fileTransfer
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OptOutOfDesktopChannelsBody}. */
    public static final class Builder {
        private Boolean clipboard;
        private Boolean fileTransfer;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>false</code>: no clipboard on this desktop, whatever the organization allows.
         *
         * @param clipboard the value
         * @return this builder
         */
        public Builder clipboard(Boolean clipboard) {
            this.clipboard = clipboard;
            return this;
        }

        /**
         * <code>false</code>: no file transfer and no shared folder on this desktop, whatever the
         * organization allows.
         *
         * @param fileTransfer the value
         * @return this builder
         */
        public Builder fileTransfer(Boolean fileTransfer) {
            this.fileTransfer = fileTransfer;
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
         * The {@code OptOutOfDesktopChannelsBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OptOutOfDesktopChannelsBody build() {
            return new OptOutOfDesktopChannelsBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code OptOutOfDesktopChannelsBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OptOutOfDesktopChannelsBody fromJson(String json) {
        return Utils.parse(json, OptOutOfDesktopChannelsBody.class);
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
