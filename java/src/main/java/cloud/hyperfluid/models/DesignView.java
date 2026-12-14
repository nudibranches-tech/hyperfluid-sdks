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
 * The Design tab (<code>GET …/products/{id}/design</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignView {
    @JsonProperty("capture")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CaptureSummary> capture = JsonField.missing();

    @JsonProperty("checks")
    private List<DesignCheck> checks;

    @JsonProperty("design_system")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesignSystemFact> designSystem = JsonField.missing();

    @JsonProperty("discovered_pages")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> discoveredPages = JsonField.missing();

    @JsonProperty("features")
    private List<DesignFeature> features;

    @JsonProperty("issues")
    private List<String> issues;

    @JsonProperty("languages")
    private List<String> languages;

    @JsonProperty("roles")
    private List<DesignRole> roles;

    @JsonProperty("screens")
    private List<DesignScreen> screens;

    @JsonProperty("source")
    private DesignSource source;

    @JsonProperty("sources")
    private List<DesignSourceOption> sources;

    @JsonProperty("template")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TemplateFact> template = JsonField.missing();

    @JsonProperty("translations")
    private List<TranslationMissing> translations;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignView() {}

    private DesignView(Builder builder) {
        this.capture = builder.capture;
        this.checks = Utils.copyList(builder.checks);
        this.designSystem = builder.designSystem;
        this.discoveredPages = builder.discoveredPages;
        this.features = Utils.copyList(builder.features);
        this.issues = Utils.copyList(builder.issues);
        this.languages = Utils.copyList(builder.languages);
        this.roles = Utils.copyList(builder.roles);
        this.screens = Utils.copyList(builder.screens);
        this.source = builder.source;
        this.sources = Utils.copyList(builder.sources);
        this.template = builder.template;
        this.translations = Utils.copyList(builder.translations);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignView}.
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
        builder.capture = capture;
        builder.checks = Utils.mutableList(checks);
        builder.designSystem = designSystem;
        builder.discoveredPages = discoveredPages;
        builder.features = Utils.mutableList(features);
        builder.issues = Utils.mutableList(issues);
        builder.languages = Utils.mutableList(languages);
        builder.roles = Utils.mutableList(roles);
        builder.screens = Utils.mutableList(screens);
        builder.source = source;
        builder.sources = Utils.mutableList(sources);
        builder.template = template;
        builder.translations = Utils.mutableList(translations);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code capture} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CaptureSummary> capture() {
        return capture.asOptional();
    }

    /**
     * The {@code checks} property.
     *
     * @return the value, never null
     */
    public List<DesignCheck> checks() {
        return Utils.required(checks, "checks");
    }

    /**
     * The {@code design_system} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DesignSystemFact> designSystem() {
        return designSystem.asOptional();
    }

    /**
     * Pages the last crawl of the app found (Describe what's built); <code>None</code>: never
     * crawled.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> discoveredPages() {
        return discoveredPages.asOptional();
    }

    /**
     * The {@code features} property.
     *
     * @return the value, never null
     */
    public List<DesignFeature> features() {
        return Utils.required(features, "features");
    }

    /**
     * What went wrong reading the Spec or <code>yggdrasil.yaml</code> at that commit.
     *
     * @return the value, never null
     */
    public List<String> issues() {
        return Utils.required(issues, "issues");
    }

    /**
     * The {@code languages} property.
     *
     * @return the value, never null
     */
    public List<String> languages() {
        return Utils.required(languages, "languages");
    }

    /**
     * The {@code roles} property.
     *
     * @return the value, never null
     */
    public List<DesignRole> roles() {
        return Utils.required(roles, "roles");
    }

    /**
     * The {@code screens} property.
     *
     * @return the value, never null
     */
    public List<DesignScreen> screens() {
        return Utils.required(screens, "screens");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public DesignSource source() {
        return Utils.required(source, "source");
    }

    /**
     * The version bar: the releases, newest first, then the head of <code>main</code>.
     *
     * @return the value, never null
     */
    public List<DesignSourceOption> sources() {
        return Utils.required(sources, "sources");
    }

    /**
     * The {@code template} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TemplateFact> template() {
        return template.asOptional();
    }

    /**
     * The {@code translations} property.
     *
     * @return the value, never null
     */
    public List<TranslationMissing> translations() {
        return Utils.required(translations, "translations");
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
        DesignView that = (DesignView) o;
        return Objects.equals(capture, that.capture)
                && Objects.equals(checks, that.checks)
                && Objects.equals(designSystem, that.designSystem)
                && Objects.equals(discoveredPages, that.discoveredPages)
                && Objects.equals(features, that.features)
                && Objects.equals(issues, that.issues)
                && Objects.equals(languages, that.languages)
                && Objects.equals(roles, that.roles)
                && Objects.equals(screens, that.screens)
                && Objects.equals(source, that.source)
                && Objects.equals(sources, that.sources)
                && Objects.equals(template, that.template)
                && Objects.equals(translations, that.translations)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                capture,
                checks,
                designSystem,
                discoveredPages,
                features,
                issues,
                languages,
                roles,
                screens,
                source,
                sources,
                template,
                translations,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignView{"
                + "capture="
                + capture
                + ", checks="
                + checks
                + ", designSystem="
                + designSystem
                + ", discoveredPages="
                + discoveredPages
                + ", features="
                + features
                + ", issues="
                + issues
                + ", languages="
                + languages
                + ", roles="
                + roles
                + ", screens="
                + screens
                + ", source="
                + source
                + ", sources="
                + sources
                + ", template="
                + template
                + ", translations="
                + translations
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignView}. */
    public static final class Builder {
        private JsonField<CaptureSummary> capture = JsonField.missing();
        private List<DesignCheck> checks;
        private JsonField<DesignSystemFact> designSystem = JsonField.missing();
        private JsonField<Integer> discoveredPages = JsonField.missing();
        private List<DesignFeature> features;
        private List<String> issues;
        private List<String> languages;
        private List<DesignRole> roles;
        private List<DesignScreen> screens;
        private DesignSource source;
        private List<DesignSourceOption> sources;
        private JsonField<TemplateFact> template = JsonField.missing();
        private List<TranslationMissing> translations;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code capture} property.
         *
         * @param capture the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder capture(CaptureSummary capture) {
            this.capture = JsonField.ofNullable(capture);
            return this;
        }

        /**
         * The {@code checks} property.
         *
         * @param checks the value
         * @return this builder
         */
        public Builder checks(List<DesignCheck> checks) {
            this.checks = Utils.mutableList(checks);
            return this;
        }

        /**
         * Adds an item to {@code checks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChecksItem(DesignCheck item) {
            if (this.checks == null) {
                this.checks = new ArrayList<>();
            }
            this.checks.add(item);
            return this;
        }

        /**
         * The {@code design_system} property.
         *
         * @param designSystem the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder designSystem(DesignSystemFact designSystem) {
            this.designSystem = JsonField.ofNullable(designSystem);
            return this;
        }

        /**
         * Pages the last crawl of the app found (Describe what's built); <code>None</code>: never
         * crawled.
         *
         * @param discoveredPages the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder discoveredPages(Integer discoveredPages) {
            this.discoveredPages = JsonField.ofNullable(discoveredPages);
            return this;
        }

        /**
         * The {@code features} property.
         *
         * @param features the value
         * @return this builder
         */
        public Builder features(List<DesignFeature> features) {
            this.features = Utils.mutableList(features);
            return this;
        }

        /**
         * Adds an item to {@code features}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFeaturesItem(DesignFeature item) {
            if (this.features == null) {
                this.features = new ArrayList<>();
            }
            this.features.add(item);
            return this;
        }

        /**
         * What went wrong reading the Spec or <code>yggdrasil.yaml</code> at that commit.
         *
         * @param issues the value
         * @return this builder
         */
        public Builder issues(List<String> issues) {
            this.issues = Utils.mutableList(issues);
            return this;
        }

        /**
         * Adds an item to {@code issues}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIssuesItem(String item) {
            if (this.issues == null) {
                this.issues = new ArrayList<>();
            }
            this.issues.add(item);
            return this;
        }

        /**
         * The {@code languages} property.
         *
         * @param languages the value
         * @return this builder
         */
        public Builder languages(List<String> languages) {
            this.languages = Utils.mutableList(languages);
            return this;
        }

        /**
         * Adds an item to {@code languages}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLanguagesItem(String item) {
            if (this.languages == null) {
                this.languages = new ArrayList<>();
            }
            this.languages.add(item);
            return this;
        }

        /**
         * The {@code roles} property.
         *
         * @param roles the value
         * @return this builder
         */
        public Builder roles(List<DesignRole> roles) {
            this.roles = Utils.mutableList(roles);
            return this;
        }

        /**
         * Adds an item to {@code roles}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRolesItem(DesignRole item) {
            if (this.roles == null) {
                this.roles = new ArrayList<>();
            }
            this.roles.add(item);
            return this;
        }

        /**
         * The {@code screens} property.
         *
         * @param screens the value
         * @return this builder
         */
        public Builder screens(List<DesignScreen> screens) {
            this.screens = Utils.mutableList(screens);
            return this;
        }

        /**
         * Adds an item to {@code screens}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScreensItem(DesignScreen item) {
            if (this.screens == null) {
                this.screens = new ArrayList<>();
            }
            this.screens.add(item);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(DesignSource source) {
            this.source = source;
            return this;
        }

        /**
         * The version bar: the releases, newest first, then the head of <code>main</code>.
         *
         * @param sources the value
         * @return this builder
         */
        public Builder sources(List<DesignSourceOption> sources) {
            this.sources = Utils.mutableList(sources);
            return this;
        }

        /**
         * Adds an item to {@code sources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSourcesItem(DesignSourceOption item) {
            if (this.sources == null) {
                this.sources = new ArrayList<>();
            }
            this.sources.add(item);
            return this;
        }

        /**
         * The {@code template} property.
         *
         * @param template the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder template(TemplateFact template) {
            this.template = JsonField.ofNullable(template);
            return this;
        }

        /**
         * The {@code translations} property.
         *
         * @param translations the value
         * @return this builder
         */
        public Builder translations(List<TranslationMissing> translations) {
            this.translations = Utils.mutableList(translations);
            return this;
        }

        /**
         * Adds an item to {@code translations}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTranslationsItem(TranslationMissing item) {
            if (this.translations == null) {
                this.translations = new ArrayList<>();
            }
            this.translations.add(item);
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
         * The {@code DesignView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignView build() {
            Utils.checkRequired(checks, "checks");
            Utils.checkRequired(features, "features");
            Utils.checkRequired(issues, "issues");
            Utils.checkRequired(languages, "languages");
            Utils.checkRequired(roles, "roles");
            Utils.checkRequired(screens, "screens");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(sources, "sources");
            Utils.checkRequired(translations, "translations");
            return new DesignView(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignView fromJson(String json) {
        return Utils.parse(json, DesignView.class);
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
