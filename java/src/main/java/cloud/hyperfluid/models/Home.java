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

/**
 * What <code>GET home</code> returns: the caller's teams and everything of the catalog.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Home {
    @JsonProperty("can_change_settings")
    private Boolean canChangeSettings;

    @JsonProperty("can_create_team")
    private Boolean canCreateTeam;

    @JsonProperty("nodes")
    private List<Node> nodes;

    @JsonProperty("products")
    private List<ProductSummary> products;

    @JsonProperty("settings")
    private CatalogSettings settings;

    @JsonProperty("suggest_solo")
    private Boolean suggestSolo;

    @JsonProperty("teams")
    private List<Team> teams;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Home() {}

    private Home(Builder builder) {
        this.canChangeSettings = builder.canChangeSettings;
        this.canCreateTeam = builder.canCreateTeam;
        this.nodes = Utils.copyList(builder.nodes);
        this.products = Utils.copyList(builder.products);
        this.settings = builder.settings;
        this.suggestSolo = builder.suggestSolo;
        this.teams = Utils.copyList(builder.teams);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Home}.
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
        builder.canChangeSettings = canChangeSettings;
        builder.canCreateTeam = canCreateTeam;
        builder.nodes = Utils.mutableList(nodes);
        builder.products = Utils.mutableList(products);
        builder.settings = settings;
        builder.suggestSolo = suggestSolo;
        builder.teams = Utils.mutableList(teams);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The caller may change the settings, the AI model among them: "Configure a model" is offered
     * to them, and a short note to everyone else. The service leaves it unset, the route sets it.
     *
     * @return the value, never null
     */
    public Boolean canChangeSettings() {
        return Utils.required(canChangeSettings, "can_change_settings");
    }

    /**
     * The caller may create a team: "Create the team for this product" is offered, else a caller in
     * no team is told to ask an administrator.
     *
     * @return the value, never null
     */
    public Boolean canCreateTeam() {
        return Utils.required(canCreateTeam, "can_create_team");
    }

    /**
     * Every group, product and part, by name.
     *
     * @return the value, never null
     */
    public List<Node> nodes() {
        return Utils.required(nodes, "nodes");
    }

    /**
     * The {@code products} property.
     *
     * @return the value, never null
     */
    public List<ProductSummary> products() {
        return Utils.required(products, "products");
    }

    /**
     * The {@code settings} property.
     *
     * @return the value, never null
     */
    public CatalogSettings settings() {
        return Utils.required(settings, "settings");
    }

    /**
     * The caller may change the settings, is the only member of the organization, and the catalog
     * has no product yet: the New product form suggests the Solo preset. Never set once the preset
     * is Solo. The service leaves it unset: the route sets it, because it costs a read of the
     * organization's members that [<code>Home::solo_candidate</code>] spares every other visit.
     *
     * @return the value, never null
     */
    public Boolean suggestSolo() {
        return Utils.required(suggestSolo, "suggest_solo");
    }

    /**
     * The {@code teams} property.
     *
     * @return the value, never null
     */
    public List<Team> teams() {
        return Utils.required(teams, "teams");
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
        Home that = (Home) o;
        return Objects.equals(canChangeSettings, that.canChangeSettings)
                && Objects.equals(canCreateTeam, that.canCreateTeam)
                && Objects.equals(nodes, that.nodes)
                && Objects.equals(products, that.products)
                && Objects.equals(settings, that.settings)
                && Objects.equals(suggestSolo, that.suggestSolo)
                && Objects.equals(teams, that.teams)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                canChangeSettings,
                canCreateTeam,
                nodes,
                products,
                settings,
                suggestSolo,
                teams,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Home{"
                + "canChangeSettings="
                + canChangeSettings
                + ", canCreateTeam="
                + canCreateTeam
                + ", nodes="
                + nodes
                + ", products="
                + products
                + ", settings="
                + settings
                + ", suggestSolo="
                + suggestSolo
                + ", teams="
                + teams
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Home}. */
    public static final class Builder {
        private Boolean canChangeSettings;
        private Boolean canCreateTeam;
        private List<Node> nodes;
        private List<ProductSummary> products;
        private CatalogSettings settings;
        private Boolean suggestSolo;
        private List<Team> teams;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The caller may change the settings, the AI model among them: "Configure a model" is
         * offered to them, and a short note to everyone else. The service leaves it unset, the
         * route sets it.
         *
         * @param canChangeSettings the value
         * @return this builder
         */
        public Builder canChangeSettings(Boolean canChangeSettings) {
            this.canChangeSettings = canChangeSettings;
            return this;
        }

        /**
         * The caller may create a team: "Create the team for this product" is offered, else a
         * caller in no team is told to ask an administrator.
         *
         * @param canCreateTeam the value
         * @return this builder
         */
        public Builder canCreateTeam(Boolean canCreateTeam) {
            this.canCreateTeam = canCreateTeam;
            return this;
        }

        /**
         * Every group, product and part, by name.
         *
         * @param nodes the value
         * @return this builder
         */
        public Builder nodes(List<Node> nodes) {
            this.nodes = Utils.mutableList(nodes);
            return this;
        }

        /**
         * Adds an item to {@code nodes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNodesItem(Node item) {
            if (this.nodes == null) {
                this.nodes = new ArrayList<>();
            }
            this.nodes.add(item);
            return this;
        }

        /**
         * The {@code products} property.
         *
         * @param products the value
         * @return this builder
         */
        public Builder products(List<ProductSummary> products) {
            this.products = Utils.mutableList(products);
            return this;
        }

        /**
         * Adds an item to {@code products}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProductsItem(ProductSummary item) {
            if (this.products == null) {
                this.products = new ArrayList<>();
            }
            this.products.add(item);
            return this;
        }

        /**
         * The {@code settings} property.
         *
         * @param settings the value
         * @return this builder
         */
        public Builder settings(CatalogSettings settings) {
            this.settings = settings;
            return this;
        }

        /**
         * The caller may change the settings, is the only member of the organization, and the
         * catalog has no product yet: the New product form suggests the Solo preset. Never set once
         * the preset is Solo. The service leaves it unset: the route sets it, because it costs a
         * read of the organization's members that [<code>Home::solo_candidate</code>] spares every
         * other visit.
         *
         * @param suggestSolo the value
         * @return this builder
         */
        public Builder suggestSolo(Boolean suggestSolo) {
            this.suggestSolo = suggestSolo;
            return this;
        }

        /**
         * The {@code teams} property.
         *
         * @param teams the value
         * @return this builder
         */
        public Builder teams(List<Team> teams) {
            this.teams = Utils.mutableList(teams);
            return this;
        }

        /**
         * Adds an item to {@code teams}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTeamsItem(Team item) {
            if (this.teams == null) {
                this.teams = new ArrayList<>();
            }
            this.teams.add(item);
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
         * The {@code Home}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Home build() {
            Utils.checkRequired(canChangeSettings, "can_change_settings");
            Utils.checkRequired(canCreateTeam, "can_create_team");
            Utils.checkRequired(nodes, "nodes");
            Utils.checkRequired(products, "products");
            Utils.checkRequired(settings, "settings");
            Utils.checkRequired(suggestSolo, "suggest_solo");
            Utils.checkRequired(teams, "teams");
            return new Home(this);
        }
    }

    /**
     * Parse {@code json} as {@code Home}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Home fromJson(String json) {
        return Utils.parse(json, Home.class);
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
