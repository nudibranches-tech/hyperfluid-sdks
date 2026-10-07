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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class AtlasArticleSummary {
    @JsonProperty("aliases")
    private List<String> aliases;

    @JsonProperty("capability_ids")
    private List<String> capabilityIds;

    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("locale")
    private String locale;

    @JsonProperty("path")
    private String path;

    @JsonProperty("personas")
    private List<String> personas;

    @JsonProperty("reading_minutes")
    private Integer readingMinutes;

    @JsonProperty("related")
    private List<String> related;

    @JsonProperty("route_refs")
    private List<String> routeRefs;

    @JsonProperty("services")
    private List<String> services;

    @JsonProperty("source_paths")
    private List<String> sourcePaths;

    @JsonProperty("summary")
    private String summary;

    @JsonProperty("title")
    private String title;

    @JsonProperty("verification")
    private AtlasVerification verification;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasArticleSummary() {}

    private AtlasArticleSummary(Builder builder) {
        this.aliases = Utils.copyList(builder.aliases);
        this.capabilityIds = Utils.copyList(builder.capabilityIds);
        this.id = builder.id;
        this.kind = builder.kind;
        this.locale = builder.locale;
        this.path = builder.path;
        this.personas = Utils.copyList(builder.personas);
        this.readingMinutes = builder.readingMinutes;
        this.related = Utils.copyList(builder.related);
        this.routeRefs = Utils.copyList(builder.routeRefs);
        this.services = Utils.copyList(builder.services);
        this.sourcePaths = Utils.copyList(builder.sourcePaths);
        this.summary = builder.summary;
        this.title = builder.title;
        this.verification = builder.verification;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasArticleSummary}.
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
        builder.aliases = Utils.mutableList(aliases);
        builder.capabilityIds = Utils.mutableList(capabilityIds);
        builder.id = id;
        builder.kind = kind;
        builder.locale = locale;
        builder.path = path;
        builder.personas = Utils.mutableList(personas);
        builder.readingMinutes = readingMinutes;
        builder.related = Utils.mutableList(related);
        builder.routeRefs = Utils.mutableList(routeRefs);
        builder.services = Utils.mutableList(services);
        builder.sourcePaths = Utils.mutableList(sourcePaths);
        builder.summary = summary;
        builder.title = title;
        builder.verification = verification;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code aliases} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> aliases() {
        return Optional.ofNullable(aliases);
    }

    /**
     * The {@code capability_ids} property.
     *
     * @return the value, never null
     */
    public List<String> capabilityIds() {
        return Utils.required(capabilityIds, "capability_ids");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code locale} property.
     *
     * @return the value, never null
     */
    public String locale() {
        return Utils.required(locale, "locale");
    }

    /**
     * The {@code path} property.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
    }

    /**
     * The {@code personas} property.
     *
     * @return the value, never null
     */
    public List<String> personas() {
        return Utils.required(personas, "personas");
    }

    /**
     * The {@code reading_minutes} property.
     *
     * @return the value, never null
     */
    public Integer readingMinutes() {
        return Utils.required(readingMinutes, "reading_minutes");
    }

    /**
     * The {@code related} property.
     *
     * @return the value, never null
     */
    public List<String> related() {
        return Utils.required(related, "related");
    }

    /**
     * The {@code route_refs} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> routeRefs() {
        return Optional.ofNullable(routeRefs);
    }

    /**
     * The {@code services} property.
     *
     * @return the value, never null
     */
    public List<String> services() {
        return Utils.required(services, "services");
    }

    /**
     * The {@code source_paths} property.
     *
     * @return the value, never null
     */
    public List<String> sourcePaths() {
        return Utils.required(sourcePaths, "source_paths");
    }

    /**
     * The {@code summary} property.
     *
     * @return the value, never null
     */
    public String summary() {
        return Utils.required(summary, "summary");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * The {@code verification} property.
     *
     * @return the value, never null
     */
    public AtlasVerification verification() {
        return Utils.required(verification, "verification");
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
        AtlasArticleSummary that = (AtlasArticleSummary) o;
        return Objects.equals(aliases, that.aliases)
                && Objects.equals(capabilityIds, that.capabilityIds)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(locale, that.locale)
                && Objects.equals(path, that.path)
                && Objects.equals(personas, that.personas)
                && Objects.equals(readingMinutes, that.readingMinutes)
                && Objects.equals(related, that.related)
                && Objects.equals(routeRefs, that.routeRefs)
                && Objects.equals(services, that.services)
                && Objects.equals(sourcePaths, that.sourcePaths)
                && Objects.equals(summary, that.summary)
                && Objects.equals(title, that.title)
                && Objects.equals(verification, that.verification)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                aliases,
                capabilityIds,
                id,
                kind,
                locale,
                path,
                personas,
                readingMinutes,
                related,
                routeRefs,
                services,
                sourcePaths,
                summary,
                title,
                verification,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasArticleSummary{"
                + "aliases="
                + aliases
                + ", capabilityIds="
                + capabilityIds
                + ", id="
                + id
                + ", kind="
                + kind
                + ", locale="
                + locale
                + ", path="
                + path
                + ", personas="
                + personas
                + ", readingMinutes="
                + readingMinutes
                + ", related="
                + related
                + ", routeRefs="
                + routeRefs
                + ", services="
                + services
                + ", sourcePaths="
                + sourcePaths
                + ", summary="
                + summary
                + ", title="
                + title
                + ", verification="
                + verification
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasArticleSummary}. */
    public static final class Builder {
        private List<String> aliases;
        private List<String> capabilityIds;
        private String id;
        private String kind;
        private String locale;
        private String path;
        private List<String> personas;
        private Integer readingMinutes;
        private List<String> related;
        private List<String> routeRefs;
        private List<String> services;
        private List<String> sourcePaths;
        private String summary;
        private String title;
        private AtlasVerification verification;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code aliases} property.
         *
         * @param aliases the value
         * @return this builder
         */
        public Builder aliases(List<String> aliases) {
            this.aliases = Utils.mutableList(aliases);
            return this;
        }

        /**
         * Adds an item to {@code aliases}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAliasesItem(String item) {
            if (this.aliases == null) {
                this.aliases = new ArrayList<>();
            }
            this.aliases.add(item);
            return this;
        }

        /**
         * The {@code capability_ids} property.
         *
         * @param capabilityIds the value
         * @return this builder
         */
        public Builder capabilityIds(List<String> capabilityIds) {
            this.capabilityIds = Utils.mutableList(capabilityIds);
            return this;
        }

        /**
         * Adds an item to {@code capability_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCapabilityIdsItem(String item) {
            if (this.capabilityIds == null) {
                this.capabilityIds = new ArrayList<>();
            }
            this.capabilityIds.add(item);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code locale} property.
         *
         * @param locale the value
         * @return this builder
         */
        public Builder locale(String locale) {
            this.locale = locale;
            return this;
        }

        /**
         * The {@code path} property.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * The {@code personas} property.
         *
         * @param personas the value
         * @return this builder
         */
        public Builder personas(List<String> personas) {
            this.personas = Utils.mutableList(personas);
            return this;
        }

        /**
         * Adds an item to {@code personas}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPersonasItem(String item) {
            if (this.personas == null) {
                this.personas = new ArrayList<>();
            }
            this.personas.add(item);
            return this;
        }

        /**
         * The {@code reading_minutes} property.
         *
         * @param readingMinutes the value
         * @return this builder
         */
        public Builder readingMinutes(Integer readingMinutes) {
            this.readingMinutes = readingMinutes;
            return this;
        }

        /**
         * The {@code related} property.
         *
         * @param related the value
         * @return this builder
         */
        public Builder related(List<String> related) {
            this.related = Utils.mutableList(related);
            return this;
        }

        /**
         * Adds an item to {@code related}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRelatedItem(String item) {
            if (this.related == null) {
                this.related = new ArrayList<>();
            }
            this.related.add(item);
            return this;
        }

        /**
         * The {@code route_refs} property.
         *
         * @param routeRefs the value
         * @return this builder
         */
        public Builder routeRefs(List<String> routeRefs) {
            this.routeRefs = Utils.mutableList(routeRefs);
            return this;
        }

        /**
         * Adds an item to {@code route_refs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRouteRefsItem(String item) {
            if (this.routeRefs == null) {
                this.routeRefs = new ArrayList<>();
            }
            this.routeRefs.add(item);
            return this;
        }

        /**
         * The {@code services} property.
         *
         * @param services the value
         * @return this builder
         */
        public Builder services(List<String> services) {
            this.services = Utils.mutableList(services);
            return this;
        }

        /**
         * Adds an item to {@code services}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addServicesItem(String item) {
            if (this.services == null) {
                this.services = new ArrayList<>();
            }
            this.services.add(item);
            return this;
        }

        /**
         * The {@code source_paths} property.
         *
         * @param sourcePaths the value
         * @return this builder
         */
        public Builder sourcePaths(List<String> sourcePaths) {
            this.sourcePaths = Utils.mutableList(sourcePaths);
            return this;
        }

        /**
         * Adds an item to {@code source_paths}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSourcePathsItem(String item) {
            if (this.sourcePaths == null) {
                this.sourcePaths = new ArrayList<>();
            }
            this.sourcePaths.add(item);
            return this;
        }

        /**
         * The {@code summary} property.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = summary;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The {@code verification} property.
         *
         * @param verification the value
         * @return this builder
         */
        public Builder verification(AtlasVerification verification) {
            this.verification = verification;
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
         * The {@code AtlasArticleSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasArticleSummary build() {
            Utils.checkRequired(capabilityIds, "capability_ids");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(locale, "locale");
            Utils.checkRequired(path, "path");
            Utils.checkRequired(personas, "personas");
            Utils.checkRequired(readingMinutes, "reading_minutes");
            Utils.checkRequired(related, "related");
            Utils.checkRequired(services, "services");
            Utils.checkRequired(sourcePaths, "source_paths");
            Utils.checkRequired(summary, "summary");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(verification, "verification");
            return new AtlasArticleSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasArticleSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasArticleSummary fromJson(String json) {
        return Utils.parse(json, AtlasArticleSummary.class);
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
