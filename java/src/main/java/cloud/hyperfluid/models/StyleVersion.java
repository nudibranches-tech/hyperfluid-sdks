// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Unions;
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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StyleVersion {
    @JsonProperty("contrast")
    private ContrastReport contrast;

    @JsonProperty("logo")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<StyleLogoView> logo = JsonField.missing();

    @JsonProperty("ui_version")
    private String uiVersion;

    @JsonProperty("values")
    private StyleValues values;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StyleVersion() {}

    private StyleVersion(Builder builder) {
        this.contrast = builder.contrast;
        this.logo = builder.logo;
        this.uiVersion = builder.uiVersion;
        this.values = builder.values;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StyleVersion}.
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
        builder.contrast = contrast;
        builder.logo = logo;
        builder.uiVersion = uiVersion;
        builder.values = values;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link StyleVersionSummary}, which this schema extends.
     *
     * @return the properties of this part
     */
    public StyleVersionSummary styleVersionSummary() {
        return Unions.convert(additionalProperties, StyleVersionSummary.class);
    }

    /**
     * The {@code contrast} property.
     *
     * @return the value, never null
     */
    public ContrastReport contrast() {
        return Utils.required(contrast, "contrast");
    }

    /**
     * The {@code logo} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<StyleLogoView> logo() {
        return logo.asOptional();
    }

    /**
     * The {@code ui_version} property.
     *
     * @return the value, never null
     */
    public String uiVersion() {
        return Utils.required(uiVersion, "ui_version");
    }

    /**
     * The {@code values} property.
     *
     * @return the value, never null
     */
    public StyleValues values() {
        return Utils.required(values, "values");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(styleVersionSummary().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        StyleVersion that = (StyleVersion) o;
        return Objects.equals(contrast, that.contrast)
                && Objects.equals(logo, that.logo)
                && Objects.equals(uiVersion, that.uiVersion)
                && Objects.equals(values, that.values)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(contrast, logo, uiVersion, values, additionalProperties);
    }

    @Override
    public String toString() {
        return "StyleVersion{"
                + "contrast="
                + contrast
                + ", logo="
                + logo
                + ", uiVersion="
                + uiVersion
                + ", values="
                + values
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StyleVersion}. */
    public static final class Builder {
        private ContrastReport contrast;
        private JsonField<StyleLogoView> logo = JsonField.missing();
        private String uiVersion;
        private StyleValues values;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link StyleVersionSummary}, which this schema extends.
         *
         * @param styleVersionSummary the properties
         * @return this builder
         */
        public Builder styleVersionSummary(StyleVersionSummary styleVersionSummary) {
            additionalProperties.putAll(Utils.properties(styleVersionSummary));
            return this;
        }

        /**
         * The {@code contrast} property.
         *
         * @param contrast the value
         * @return this builder
         */
        public Builder contrast(ContrastReport contrast) {
            this.contrast = contrast;
            return this;
        }

        /**
         * The {@code logo} property.
         *
         * @param logo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder logo(StyleLogoView logo) {
            this.logo = JsonField.ofNullable(logo);
            return this;
        }

        /**
         * The {@code ui_version} property.
         *
         * @param uiVersion the value
         * @return this builder
         */
        public Builder uiVersion(String uiVersion) {
            this.uiVersion = uiVersion;
            return this;
        }

        /**
         * The {@code values} property.
         *
         * @param values the value
         * @return this builder
         */
        public Builder values(StyleValues values) {
            this.values = values;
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
         * The {@code StyleVersion}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StyleVersion build() {
            Utils.checkRequired(contrast, "contrast");
            Utils.checkRequired(uiVersion, "ui_version");
            Utils.checkRequired(values, "values");
            return new StyleVersion(this);
        }
    }

    /**
     * Parse {@code json} as {@code StyleVersion}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StyleVersion fromJson(String json) {
        return Utils.parse(json, StyleVersion.class);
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
