// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StyleVersionSummary {
    @JsonProperty("note")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> note = JsonField.missing();

    @JsonProperty("published_at")
    private OffsetDateTime publishedAt;

    @JsonProperty("published_by")
    private UUID publishedBy;

    @JsonProperty("published_by_name")
    private String publishedByName;

    @JsonProperty("theme_sha256")
    private String themeSha256;

    @JsonProperty("version")
    private Integer version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StyleVersionSummary() {}

    private StyleVersionSummary(Builder builder) {
        this.note = builder.note;
        this.publishedAt = builder.publishedAt;
        this.publishedBy = builder.publishedBy;
        this.publishedByName = builder.publishedByName;
        this.themeSha256 = builder.themeSha256;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StyleVersionSummary}.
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
        builder.note = note;
        builder.publishedAt = publishedAt;
        builder.publishedBy = publishedBy;
        builder.publishedByName = publishedByName;
        builder.themeSha256 = themeSha256;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code note} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> note() {
        return note.asOptional();
    }

    /**
     * The {@code published_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime publishedAt() {
        return Utils.required(publishedAt, "published_at");
    }

    /**
     * The {@code published_by} property.
     *
     * @return the value, never null
     */
    public UUID publishedBy() {
        return Utils.required(publishedBy, "published_by");
    }

    /**
     * The {@code published_by_name} property.
     *
     * @return the value, never null
     */
    public String publishedByName() {
        return Utils.required(publishedByName, "published_by_name");
    }

    /**
     * The {@code theme_sha256} property.
     *
     * @return the value, never null
     */
    public String themeSha256() {
        return Utils.required(themeSha256, "theme_sha256");
    }

    /**
     * The {@code version} property.
     *
     * @return the value, never null
     */
    public Integer version() {
        return Utils.required(version, "version");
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
        StyleVersionSummary that = (StyleVersionSummary) o;
        return Objects.equals(note, that.note)
                && Objects.equals(publishedAt, that.publishedAt)
                && Objects.equals(publishedBy, that.publishedBy)
                && Objects.equals(publishedByName, that.publishedByName)
                && Objects.equals(themeSha256, that.themeSha256)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                note,
                publishedAt,
                publishedBy,
                publishedByName,
                themeSha256,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "StyleVersionSummary{"
                + "note="
                + note
                + ", publishedAt="
                + publishedAt
                + ", publishedBy="
                + publishedBy
                + ", publishedByName="
                + publishedByName
                + ", themeSha256="
                + themeSha256
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StyleVersionSummary}. */
    public static final class Builder {
        private JsonField<String> note = JsonField.missing();
        private OffsetDateTime publishedAt;
        private UUID publishedBy;
        private String publishedByName;
        private String themeSha256;
        private Integer version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code note} property.
         *
         * @param note the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder note(String note) {
            this.note = JsonField.ofNullable(note);
            return this;
        }

        /**
         * The {@code published_at} property.
         *
         * @param publishedAt the value
         * @return this builder
         */
        public Builder publishedAt(OffsetDateTime publishedAt) {
            this.publishedAt = publishedAt;
            return this;
        }

        /**
         * The {@code published_by} property.
         *
         * @param publishedBy the value
         * @return this builder
         */
        public Builder publishedBy(UUID publishedBy) {
            this.publishedBy = publishedBy;
            return this;
        }

        /**
         * The {@code published_by_name} property.
         *
         * @param publishedByName the value
         * @return this builder
         */
        public Builder publishedByName(String publishedByName) {
            this.publishedByName = publishedByName;
            return this;
        }

        /**
         * The {@code theme_sha256} property.
         *
         * @param themeSha256 the value
         * @return this builder
         */
        public Builder themeSha256(String themeSha256) {
            this.themeSha256 = themeSha256;
            return this;
        }

        /**
         * The {@code version} property.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = version;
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
         * The {@code StyleVersionSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StyleVersionSummary build() {
            Utils.checkRequired(publishedAt, "published_at");
            Utils.checkRequired(publishedBy, "published_by");
            Utils.checkRequired(publishedByName, "published_by_name");
            Utils.checkRequired(themeSha256, "theme_sha256");
            Utils.checkRequired(version, "version");
            return new StyleVersionSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code StyleVersionSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StyleVersionSummary fromJson(String json) {
        return Utils.parse(json, StyleVersionSummary.class);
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
