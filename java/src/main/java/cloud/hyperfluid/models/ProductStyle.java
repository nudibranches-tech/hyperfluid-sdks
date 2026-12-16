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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Where a product stands against the catalog Style, read from its <code>main</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProductStyle {
    @JsonProperty("applied")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> applied = JsonField.missing();

    @JsonProperty("latest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> latest = JsonField.missing();

    @JsonProperty("open_change")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<StyleApplyRef> openChange = JsonField.missing();

    @JsonProperty("theme_modified")
    private Boolean themeModified;

    @JsonProperty("ui_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> uiVersion = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProductStyle() {}

    private ProductStyle(Builder builder) {
        this.applied = builder.applied;
        this.latest = builder.latest;
        this.openChange = builder.openChange;
        this.themeModified = builder.themeModified;
        this.uiVersion = builder.uiVersion;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProductStyle}.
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
        builder.applied = applied;
        builder.latest = latest;
        builder.openChange = openChange;
        builder.themeModified = themeModified;
        builder.uiVersion = uiVersion;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The version whose <code>theme.css</code> is on <code>main</code>, byte for byte (D5).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> applied() {
        return applied.asOptional();
    }

    /**
     * The newest published version.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> latest() {
        return latest.asOptional();
    }

    /**
     * The {@code open_change} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<StyleApplyRef> openChange() {
        return openChange.asOptional();
    }

    /**
     * <code>theme.css</code> is on <code>main</code> and is no published version (edited, or its
     * header forged).
     *
     * @return the value, never null
     */
    public Boolean themeModified() {
        return Utils.required(themeModified, "theme_modified");
    }

    /**
     * The design system of the product, as <code>yggdrasil.yaml</code> names it (<code>
     * yggdrasil-ui&#64;1.1</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> uiVersion() {
        return uiVersion.asOptional();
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
        ProductStyle that = (ProductStyle) o;
        return Objects.equals(applied, that.applied)
                && Objects.equals(latest, that.latest)
                && Objects.equals(openChange, that.openChange)
                && Objects.equals(themeModified, that.themeModified)
                && Objects.equals(uiVersion, that.uiVersion)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                applied, latest, openChange, themeModified, uiVersion, additionalProperties);
    }

    @Override
    public String toString() {
        return "ProductStyle{"
                + "applied="
                + applied
                + ", latest="
                + latest
                + ", openChange="
                + openChange
                + ", themeModified="
                + themeModified
                + ", uiVersion="
                + uiVersion
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProductStyle}. */
    public static final class Builder {
        private JsonField<Integer> applied = JsonField.missing();
        private JsonField<Integer> latest = JsonField.missing();
        private JsonField<StyleApplyRef> openChange = JsonField.missing();
        private Boolean themeModified;
        private JsonField<String> uiVersion = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The version whose <code>theme.css</code> is on <code>main</code>, byte for byte (D5).
         *
         * @param applied the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder applied(Integer applied) {
            this.applied = JsonField.ofNullable(applied);
            return this;
        }

        /**
         * The newest published version.
         *
         * @param latest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder latest(Integer latest) {
            this.latest = JsonField.ofNullable(latest);
            return this;
        }

        /**
         * The {@code open_change} property.
         *
         * @param openChange the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder openChange(StyleApplyRef openChange) {
            this.openChange = JsonField.ofNullable(openChange);
            return this;
        }

        /**
         * <code>theme.css</code> is on <code>main</code> and is no published version (edited, or
         * its header forged).
         *
         * @param themeModified the value
         * @return this builder
         */
        public Builder themeModified(Boolean themeModified) {
            this.themeModified = themeModified;
            return this;
        }

        /**
         * The design system of the product, as <code>yggdrasil.yaml</code> names it (<code>
         * yggdrasil-ui&#64;1.1</code>).
         *
         * @param uiVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder uiVersion(String uiVersion) {
            this.uiVersion = JsonField.ofNullable(uiVersion);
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
         * The {@code ProductStyle}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProductStyle build() {
            Utils.checkRequired(themeModified, "theme_modified");
            return new ProductStyle(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProductStyle}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProductStyle fromJson(String json) {
        return Utils.parse(json, ProductStyle.class);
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
