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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProductView {
    @JsonProperty("changes")
    private List<Change> changes;

    @JsonProperty("coverage")
    private Coverage coverage;

    @JsonProperty("my_draft")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ChangeSummary> myDraft = JsonField.missing();

    @JsonProperty("needs_owner")
    private Boolean needsOwner;

    @JsonProperty("needs_steward")
    private Boolean needsSteward;

    @JsonProperty("owner")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Team> owner = JsonField.missing();

    @JsonProperty("parts")
    private List<Node> parts;

    @JsonProperty("path")
    private List<Node> path;

    @JsonProperty("product")
    private Node product;

    @JsonProperty("release_in_progress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseSummary> releaseInProgress = JsonField.missing();

    @JsonProperty("releases")
    private List<ReleaseSummary> releases;

    @JsonProperty("steward")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Team> steward = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProductView() {}

    private ProductView(Builder builder) {
        this.changes = Utils.copyList(builder.changes);
        this.coverage = builder.coverage;
        this.myDraft = builder.myDraft;
        this.needsOwner = builder.needsOwner;
        this.needsSteward = builder.needsSteward;
        this.owner = builder.owner;
        this.parts = Utils.copyList(builder.parts);
        this.path = Utils.copyList(builder.path);
        this.product = builder.product;
        this.releaseInProgress = builder.releaseInProgress;
        this.releases = Utils.copyList(builder.releases);
        this.steward = builder.steward;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProductView}.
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
        builder.changes = Utils.mutableList(changes);
        builder.coverage = coverage;
        builder.myDraft = myDraft;
        builder.needsOwner = needsOwner;
        builder.needsSteward = needsSteward;
        builder.owner = owner;
        builder.parts = Utils.mutableList(parts);
        builder.path = Utils.mutableList(path);
        builder.product = product;
        builder.releaseInProgress = releaseInProgress;
        builder.releases = Utils.mutableList(releases);
        builder.steward = steward;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The live Changes (drafts and in review), then the last 20 merged.
     *
     * @return the value, never null
     */
    public List<Change> changes() {
        return Utils.required(changes, "changes");
    }

    /**
     * The {@code coverage} property.
     *
     * @return the value, never null
     */
    public Coverage coverage() {
        return Utils.required(coverage, "coverage");
    }

    /**
     * The {@code my_draft} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ChangeSummary> myDraft() {
        return myDraft.asOptional();
    }

    /**
     * The owner group is gone: approve, merge, release and pin refuse.
     *
     * @return the value, never null
     */
    public Boolean needsOwner() {
        return Utils.required(needsOwner, "needs_owner");
    }

    /**
     * A steward was required and its group is gone.
     *
     * @return the value, never null
     */
    public Boolean needsSteward() {
        return Utils.required(needsSteward, "needs_steward");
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
     * The {@code parts} property.
     *
     * @return the value, never null
     */
    public List<Node> parts() {
        return Utils.required(parts, "parts");
    }

    /**
     * The ancestors, the root first.
     *
     * @return the value, never null
     */
    public List<Node> path() {
        return Utils.required(path, "path");
    }

    /**
     * The {@code product} property.
     *
     * @return the value, never null
     */
    public Node product() {
        return Utils.required(product, "product");
    }

    /**
     * The {@code release_in_progress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseSummary> releaseInProgress() {
        return releaseInProgress.asOptional();
    }

    /**
     * The last 20 releases.
     *
     * @return the value, never null
     */
    public List<ReleaseSummary> releases() {
        return Utils.required(releases, "releases");
    }

    /**
     * The {@code steward} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Team> steward() {
        return steward.asOptional();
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
        ProductView that = (ProductView) o;
        return Objects.equals(changes, that.changes)
                && Objects.equals(coverage, that.coverage)
                && Objects.equals(myDraft, that.myDraft)
                && Objects.equals(needsOwner, that.needsOwner)
                && Objects.equals(needsSteward, that.needsSteward)
                && Objects.equals(owner, that.owner)
                && Objects.equals(parts, that.parts)
                && Objects.equals(path, that.path)
                && Objects.equals(product, that.product)
                && Objects.equals(releaseInProgress, that.releaseInProgress)
                && Objects.equals(releases, that.releases)
                && Objects.equals(steward, that.steward)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                changes,
                coverage,
                myDraft,
                needsOwner,
                needsSteward,
                owner,
                parts,
                path,
                product,
                releaseInProgress,
                releases,
                steward,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ProductView{"
                + "changes="
                + changes
                + ", coverage="
                + coverage
                + ", myDraft="
                + myDraft
                + ", needsOwner="
                + needsOwner
                + ", needsSteward="
                + needsSteward
                + ", owner="
                + owner
                + ", parts="
                + parts
                + ", path="
                + path
                + ", product="
                + product
                + ", releaseInProgress="
                + releaseInProgress
                + ", releases="
                + releases
                + ", steward="
                + steward
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProductView}. */
    public static final class Builder {
        private List<Change> changes;
        private Coverage coverage;
        private JsonField<ChangeSummary> myDraft = JsonField.missing();
        private Boolean needsOwner;
        private Boolean needsSteward;
        private JsonField<Team> owner = JsonField.missing();
        private List<Node> parts;
        private List<Node> path;
        private Node product;
        private JsonField<ReleaseSummary> releaseInProgress = JsonField.missing();
        private List<ReleaseSummary> releases;
        private JsonField<Team> steward = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The live Changes (drafts and in review), then the last 20 merged.
         *
         * @param changes the value
         * @return this builder
         */
        public Builder changes(List<Change> changes) {
            this.changes = Utils.mutableList(changes);
            return this;
        }

        /**
         * Adds an item to {@code changes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChangesItem(Change item) {
            if (this.changes == null) {
                this.changes = new ArrayList<>();
            }
            this.changes.add(item);
            return this;
        }

        /**
         * The {@code coverage} property.
         *
         * @param coverage the value
         * @return this builder
         */
        public Builder coverage(Coverage coverage) {
            this.coverage = coverage;
            return this;
        }

        /**
         * The {@code my_draft} property.
         *
         * @param myDraft the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder myDraft(ChangeSummary myDraft) {
            this.myDraft = JsonField.ofNullable(myDraft);
            return this;
        }

        /**
         * The owner group is gone: approve, merge, release and pin refuse.
         *
         * @param needsOwner the value
         * @return this builder
         */
        public Builder needsOwner(Boolean needsOwner) {
            this.needsOwner = needsOwner;
            return this;
        }

        /**
         * A steward was required and its group is gone.
         *
         * @param needsSteward the value
         * @return this builder
         */
        public Builder needsSteward(Boolean needsSteward) {
            this.needsSteward = needsSteward;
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
         * The {@code parts} property.
         *
         * @param parts the value
         * @return this builder
         */
        public Builder parts(List<Node> parts) {
            this.parts = Utils.mutableList(parts);
            return this;
        }

        /**
         * Adds an item to {@code parts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartsItem(Node item) {
            if (this.parts == null) {
                this.parts = new ArrayList<>();
            }
            this.parts.add(item);
            return this;
        }

        /**
         * The ancestors, the root first.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(List<Node> path) {
            this.path = Utils.mutableList(path);
            return this;
        }

        /**
         * Adds an item to {@code path}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPathItem(Node item) {
            if (this.path == null) {
                this.path = new ArrayList<>();
            }
            this.path.add(item);
            return this;
        }

        /**
         * The {@code product} property.
         *
         * @param product the value
         * @return this builder
         */
        public Builder product(Node product) {
            this.product = product;
            return this;
        }

        /**
         * The {@code release_in_progress} property.
         *
         * @param releaseInProgress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder releaseInProgress(ReleaseSummary releaseInProgress) {
            this.releaseInProgress = JsonField.ofNullable(releaseInProgress);
            return this;
        }

        /**
         * The last 20 releases.
         *
         * @param releases the value
         * @return this builder
         */
        public Builder releases(List<ReleaseSummary> releases) {
            this.releases = Utils.mutableList(releases);
            return this;
        }

        /**
         * Adds an item to {@code releases}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addReleasesItem(ReleaseSummary item) {
            if (this.releases == null) {
                this.releases = new ArrayList<>();
            }
            this.releases.add(item);
            return this;
        }

        /**
         * The {@code steward} property.
         *
         * @param steward the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder steward(Team steward) {
            this.steward = JsonField.ofNullable(steward);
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
         * The {@code ProductView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProductView build() {
            Utils.checkRequired(changes, "changes");
            Utils.checkRequired(coverage, "coverage");
            Utils.checkRequired(needsOwner, "needs_owner");
            Utils.checkRequired(needsSteward, "needs_steward");
            Utils.checkRequired(parts, "parts");
            Utils.checkRequired(path, "path");
            Utils.checkRequired(product, "product");
            Utils.checkRequired(releases, "releases");
            return new ProductView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProductView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProductView fromJson(String json) {
        return Utils.parse(json, ProductView.class);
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
