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
import java.util.UUID;

/**
 * One app of the catalog.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PortfolioApp {
    @JsonProperty("changing")
    private Boolean changing;

    @JsonProperty("exposed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> exposed = JsonField.missing();

    @JsonProperty("health")
    private AppHealth health;

    @JsonProperty("in_use")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PinnedRelease> inUse = JsonField.missing();

    @JsonProperty("model_purposes")
    private List<String> modelPurposes;

    @JsonProperty("name")
    private String name;

    @JsonProperty("owner")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Team> owner = JsonField.missing();

    @JsonProperty("product_id")
    private UUID productId;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("unread")
    private Boolean unread;

    @JsonProperty("uses")
    private List<YggResourceKind> uses;

    @JsonProperty("waiting")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PortfolioWaiting> waiting = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PortfolioApp() {}

    private PortfolioApp(Builder builder) {
        this.changing = builder.changing;
        this.exposed = builder.exposed;
        this.health = builder.health;
        this.inUse = builder.inUse;
        this.modelPurposes = Utils.copyList(builder.modelPurposes);
        this.name = builder.name;
        this.owner = builder.owner;
        this.productId = builder.productId;
        this.slug = builder.slug;
        this.unread = builder.unread;
        this.uses = Utils.copyList(builder.uses);
        this.waiting = builder.waiting;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PortfolioApp}.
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
        builder.changing = changing;
        builder.exposed = exposed;
        builder.health = health;
        builder.inUse = inUse;
        builder.modelPurposes = Utils.mutableList(modelPurposes);
        builder.name = name;
        builder.owner = owner;
        builder.productId = productId;
        builder.slug = slug;
        builder.unread = unread;
        builder.uses = Utils.mutableList(uses);
        builder.waiting = waiting;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Some work is in progress: a draft, a version in review, or an applied one not in use yet.
     *
     * @return the value, never null
     */
    public Boolean changing() {
        return Utils.required(changing, "changing");
    }

    /**
     * The version in use has a part exposed on its public route, so reachable from outside the
     * organization; absent when nothing is in use.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> exposed() {
        return exposed.asOptional();
    }

    /**
     * The {@code health} property.
     *
     * @return the value, never null
     */
    public AppHealth health() {
        return Utils.required(health, "health");
    }

    /**
     * The {@code in_use} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PinnedRelease> inUse() {
        return inUse.asOptional();
    }

    /**
     * What the AI models of the version in use are for (<code>chat</code>, <code>ocr</code>...),
     * each once.
     *
     * @return the value, never null
     */
    public List<String> modelPurposes() {
        return Utils.required(modelPurposes, "model_purposes");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code owner} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Team> owner() {
        return owner.asOptional();
    }

    /**
     * The {@code product_id} property.
     *
     * @return the value, never null
     */
    public UUID productId() {
        return Utils.required(productId, "product_id");
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * Part of the app's state could not be read (its next step, or its version in use): the row
     * shows what was read.
     *
     * @return the value, never null
     */
    public Boolean unread() {
        return Utils.required(unread, "unread");
    }

    /**
     * The kinds of resource the version in use has, each once.
     *
     * @return the value, never null
     */
    public List<YggResourceKind> uses() {
        return Utils.required(uses, "uses");
    }

    /**
     * The {@code waiting} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PortfolioWaiting> waiting() {
        return waiting.asOptional();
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
        PortfolioApp that = (PortfolioApp) o;
        return Objects.equals(changing, that.changing)
                && Objects.equals(exposed, that.exposed)
                && Objects.equals(health, that.health)
                && Objects.equals(inUse, that.inUse)
                && Objects.equals(modelPurposes, that.modelPurposes)
                && Objects.equals(name, that.name)
                && Objects.equals(owner, that.owner)
                && Objects.equals(productId, that.productId)
                && Objects.equals(slug, that.slug)
                && Objects.equals(unread, that.unread)
                && Objects.equals(uses, that.uses)
                && Objects.equals(waiting, that.waiting)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                changing,
                exposed,
                health,
                inUse,
                modelPurposes,
                name,
                owner,
                productId,
                slug,
                unread,
                uses,
                waiting,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PortfolioApp{"
                + "changing="
                + changing
                + ", exposed="
                + exposed
                + ", health="
                + health
                + ", inUse="
                + inUse
                + ", modelPurposes="
                + modelPurposes
                + ", name="
                + name
                + ", owner="
                + owner
                + ", productId="
                + productId
                + ", slug="
                + slug
                + ", unread="
                + unread
                + ", uses="
                + uses
                + ", waiting="
                + waiting
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PortfolioApp}. */
    public static final class Builder {
        private Boolean changing;
        private JsonField<Boolean> exposed = JsonField.missing();
        private AppHealth health;
        private JsonField<PinnedRelease> inUse = JsonField.missing();
        private List<String> modelPurposes;
        private String name;
        private JsonField<Team> owner = JsonField.missing();
        private UUID productId;
        private String slug;
        private Boolean unread;
        private List<YggResourceKind> uses;
        private JsonField<PortfolioWaiting> waiting = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Some work is in progress: a draft, a version in review, or an applied one not in use yet.
         *
         * @param changing the value
         * @return this builder
         */
        public Builder changing(Boolean changing) {
            this.changing = changing;
            return this;
        }

        /**
         * The version in use has a part exposed on its public route, so reachable from outside the
         * organization; absent when nothing is in use.
         *
         * @param exposed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exposed(Boolean exposed) {
            this.exposed = JsonField.ofNullable(exposed);
            return this;
        }

        /**
         * The {@code health} property.
         *
         * @param health the value
         * @return this builder
         */
        public Builder health(AppHealth health) {
            this.health = health;
            return this;
        }

        /**
         * The {@code in_use} property.
         *
         * @param inUse the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inUse(PinnedRelease inUse) {
            this.inUse = JsonField.ofNullable(inUse);
            return this;
        }

        /**
         * What the AI models of the version in use are for (<code>chat</code>, <code>ocr</code>
         * ...), each once.
         *
         * @param modelPurposes the value
         * @return this builder
         */
        public Builder modelPurposes(List<String> modelPurposes) {
            this.modelPurposes = Utils.mutableList(modelPurposes);
            return this;
        }

        /**
         * Adds an item to {@code model_purposes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addModelPurposesItem(String item) {
            if (this.modelPurposes == null) {
                this.modelPurposes = new ArrayList<>();
            }
            this.modelPurposes.add(item);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code owner} property.
         *
         * @param owner the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder owner(Team owner) {
            this.owner = JsonField.ofNullable(owner);
            return this;
        }

        /**
         * The {@code product_id} property.
         *
         * @param productId the value
         * @return this builder
         */
        public Builder productId(UUID productId) {
            this.productId = productId;
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * Part of the app's state could not be read (its next step, or its version in use): the row
         * shows what was read.
         *
         * @param unread the value
         * @return this builder
         */
        public Builder unread(Boolean unread) {
            this.unread = unread;
            return this;
        }

        /**
         * The kinds of resource the version in use has, each once.
         *
         * @param uses the value
         * @return this builder
         */
        public Builder uses(List<YggResourceKind> uses) {
            this.uses = Utils.mutableList(uses);
            return this;
        }

        /**
         * Adds an item to {@code uses}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUsesItem(YggResourceKind item) {
            if (this.uses == null) {
                this.uses = new ArrayList<>();
            }
            this.uses.add(item);
            return this;
        }

        /**
         * The {@code waiting} property.
         *
         * @param waiting the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder waiting(PortfolioWaiting waiting) {
            this.waiting = JsonField.ofNullable(waiting);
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
         * The {@code PortfolioApp}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PortfolioApp build() {
            Utils.checkRequired(changing, "changing");
            Utils.checkRequired(health, "health");
            Utils.checkRequired(modelPurposes, "model_purposes");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(productId, "product_id");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(unread, "unread");
            Utils.checkRequired(uses, "uses");
            return new PortfolioApp(this);
        }
    }

    /**
     * Parse {@code json} as {@code PortfolioApp}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PortfolioApp fromJson(String json) {
        return Utils.parse(json, PortfolioApp.class);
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
