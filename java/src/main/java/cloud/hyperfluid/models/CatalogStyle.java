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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The Style of a catalog. <code>revision</code> 0 means no row yet: the first write creates it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CatalogStyle {
    @JsonProperty("can_edit_style")
    private Boolean canEditStyle;

    @JsonProperty("can_name_editors")
    private Boolean canNameEditors;

    @JsonProperty("contrast")
    private ContrastReport contrast;

    @JsonProperty("contrast_pairs")
    private List<ContrastPair> contrastPairs;

    @JsonProperty("defaults")
    private StyleDefaults defaults;

    @JsonProperty("draft")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<StyleDraft> draft = JsonField.missing();

    @JsonProperty("editors")
    private StyleEditors editors;

    @JsonProperty("fonts")
    private List<FontOption> fonts;

    @JsonProperty("published")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<StyleVersionSummary> published = JsonField.missing();

    @JsonProperty("revision")
    private Integer revision;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CatalogStyle() {}

    private CatalogStyle(Builder builder) {
        this.canEditStyle = builder.canEditStyle;
        this.canNameEditors = builder.canNameEditors;
        this.contrast = builder.contrast;
        this.contrastPairs = Utils.copyList(builder.contrastPairs);
        this.defaults = builder.defaults;
        this.draft = builder.draft;
        this.editors = builder.editors;
        this.fonts = Utils.copyList(builder.fonts);
        this.published = builder.published;
        this.revision = builder.revision;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CatalogStyle}.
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
        builder.canEditStyle = canEditStyle;
        builder.canNameEditors = canNameEditors;
        builder.contrast = contrast;
        builder.contrastPairs = Utils.mutableList(contrastPairs);
        builder.defaults = defaults;
        builder.draft = draft;
        builder.editors = editors;
        builder.fonts = Utils.mutableList(fonts);
        builder.published = published;
        builder.revision = revision;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code can_edit_style} property.
     *
     * @return the value, never null
     */
    public Boolean canEditStyle() {
        return Utils.required(canEditStyle, "can_edit_style");
    }

    /**
     * The {@code can_name_editors} property.
     *
     * @return the value, never null
     */
    public Boolean canNameEditors() {
        return Utils.required(canNameEditors, "can_name_editors");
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
     * The {@code contrast_pairs} property.
     *
     * @return the value, never null
     */
    public List<ContrastPair> contrastPairs() {
        return Utils.required(contrastPairs, "contrast_pairs");
    }

    /**
     * The {@code defaults} property.
     *
     * @return the value, never null
     */
    public StyleDefaults defaults() {
        return Utils.required(defaults, "defaults");
    }

    /**
     * The {@code draft} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<StyleDraft> draft() {
        return draft.asOptional();
    }

    /**
     * The {@code editors} property.
     *
     * @return the value, never null
     */
    public StyleEditors editors() {
        return Utils.required(editors, "editors");
    }

    /**
     * The {@code fonts} property.
     *
     * @return the value, never null
     */
    public List<FontOption> fonts() {
        return Utils.required(fonts, "fonts");
    }

    /**
     * The {@code published} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<StyleVersionSummary> published() {
        return published.asOptional();
    }

    /**
     * The {@code revision} property.
     *
     * @return the value, never null
     */
    public Integer revision() {
        return Utils.required(revision, "revision");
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
        CatalogStyle that = (CatalogStyle) o;
        return Objects.equals(canEditStyle, that.canEditStyle)
                && Objects.equals(canNameEditors, that.canNameEditors)
                && Objects.equals(contrast, that.contrast)
                && Objects.equals(contrastPairs, that.contrastPairs)
                && Objects.equals(defaults, that.defaults)
                && Objects.equals(draft, that.draft)
                && Objects.equals(editors, that.editors)
                && Objects.equals(fonts, that.fonts)
                && Objects.equals(published, that.published)
                && Objects.equals(revision, that.revision)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                canEditStyle,
                canNameEditors,
                contrast,
                contrastPairs,
                defaults,
                draft,
                editors,
                fonts,
                published,
                revision,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CatalogStyle{"
                + "canEditStyle="
                + canEditStyle
                + ", canNameEditors="
                + canNameEditors
                + ", contrast="
                + contrast
                + ", contrastPairs="
                + contrastPairs
                + ", defaults="
                + defaults
                + ", draft="
                + draft
                + ", editors="
                + editors
                + ", fonts="
                + fonts
                + ", published="
                + published
                + ", revision="
                + revision
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CatalogStyle}. */
    public static final class Builder {
        private Boolean canEditStyle;
        private Boolean canNameEditors;
        private ContrastReport contrast;
        private List<ContrastPair> contrastPairs;
        private StyleDefaults defaults;
        private JsonField<StyleDraft> draft = JsonField.missing();
        private StyleEditors editors;
        private List<FontOption> fonts;
        private JsonField<StyleVersionSummary> published = JsonField.missing();
        private Integer revision;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code can_edit_style} property.
         *
         * @param canEditStyle the value
         * @return this builder
         */
        public Builder canEditStyle(Boolean canEditStyle) {
            this.canEditStyle = canEditStyle;
            return this;
        }

        /**
         * The {@code can_name_editors} property.
         *
         * @param canNameEditors the value
         * @return this builder
         */
        public Builder canNameEditors(Boolean canNameEditors) {
            this.canNameEditors = canNameEditors;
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
         * The {@code contrast_pairs} property.
         *
         * @param contrastPairs the value
         * @return this builder
         */
        public Builder contrastPairs(List<ContrastPair> contrastPairs) {
            this.contrastPairs = Utils.mutableList(contrastPairs);
            return this;
        }

        /**
         * Adds an item to {@code contrast_pairs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addContrastPairsItem(ContrastPair item) {
            if (this.contrastPairs == null) {
                this.contrastPairs = new ArrayList<>();
            }
            this.contrastPairs.add(item);
            return this;
        }

        /**
         * The {@code defaults} property.
         *
         * @param defaults the value
         * @return this builder
         */
        public Builder defaults(StyleDefaults defaults) {
            this.defaults = defaults;
            return this;
        }

        /**
         * The {@code draft} property.
         *
         * @param draft the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder draft(StyleDraft draft) {
            this.draft = JsonField.ofNullable(draft);
            return this;
        }

        /**
         * The {@code editors} property.
         *
         * @param editors the value
         * @return this builder
         */
        public Builder editors(StyleEditors editors) {
            this.editors = editors;
            return this;
        }

        /**
         * The {@code fonts} property.
         *
         * @param fonts the value
         * @return this builder
         */
        public Builder fonts(List<FontOption> fonts) {
            this.fonts = Utils.mutableList(fonts);
            return this;
        }

        /**
         * Adds an item to {@code fonts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFontsItem(FontOption item) {
            if (this.fonts == null) {
                this.fonts = new ArrayList<>();
            }
            this.fonts.add(item);
            return this;
        }

        /**
         * The {@code published} property.
         *
         * @param published the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder published(StyleVersionSummary published) {
            this.published = JsonField.ofNullable(published);
            return this;
        }

        /**
         * The {@code revision} property.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(Integer revision) {
            this.revision = revision;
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
         * The {@code CatalogStyle}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CatalogStyle build() {
            Utils.checkRequired(canEditStyle, "can_edit_style");
            Utils.checkRequired(canNameEditors, "can_name_editors");
            Utils.checkRequired(contrast, "contrast");
            Utils.checkRequired(contrastPairs, "contrast_pairs");
            Utils.checkRequired(defaults, "defaults");
            Utils.checkRequired(editors, "editors");
            Utils.checkRequired(fonts, "fonts");
            Utils.checkRequired(revision, "revision");
            return new CatalogStyle(this);
        }
    }

    /**
     * Parse {@code json} as {@code CatalogStyle}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CatalogStyle fromJson(String json) {
        return Utils.parse(json, CatalogStyle.class);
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
