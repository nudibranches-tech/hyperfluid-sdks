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
import java.util.UUID;

/**
 * Audit payload for <code>manifests/apply</code>: where, how many documents ended each way. The
 * documents themselves are never recorded.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ManifestsAppliedLog {
    @JsonProperty("created")
    private Integer created;

    @JsonProperty("dry_run")
    private Boolean dryRun;

    @JsonProperty("exists")
    private Integer exists;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("harbor_slug")
    private String harborSlug;

    @JsonProperty("refused")
    private Integer refused;

    @JsonProperty("would_create")
    private Integer wouldCreate;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManifestsAppliedLog() {}

    private ManifestsAppliedLog(Builder builder) {
        this.created = builder.created;
        this.dryRun = builder.dryRun;
        this.exists = builder.exists;
        this.harborId = builder.harborId;
        this.harborSlug = builder.harborSlug;
        this.refused = builder.refused;
        this.wouldCreate = builder.wouldCreate;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManifestsAppliedLog}.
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
        builder.created = created;
        builder.dryRun = dryRun;
        builder.exists = exists;
        builder.harborId = harborId;
        builder.harborSlug = harborSlug;
        builder.refused = refused;
        builder.wouldCreate = wouldCreate;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created} property.
     *
     * @return the value, never null
     */
    public Integer created() {
        return Utils.required(created, "created");
    }

    /**
     * True when nothing was created, whatever the documents were.
     *
     * @return the value, never null
     */
    public Boolean dryRun() {
        return Utils.required(dryRun, "dry_run");
    }

    /**
     * The {@code exists} property.
     *
     * @return the value, never null
     */
    public Integer exists() {
        return Utils.required(exists, "exists");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code harbor_slug} property.
     *
     * @return the value, never null
     */
    public String harborSlug() {
        return Utils.required(harborSlug, "harbor_slug");
    }

    /**
     * The {@code refused} property.
     *
     * @return the value, never null
     */
    public Integer refused() {
        return Utils.required(refused, "refused");
    }

    /**
     * The {@code would_create} property.
     *
     * @return the value, never null
     */
    public Integer wouldCreate() {
        return Utils.required(wouldCreate, "would_create");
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
        ManifestsAppliedLog that = (ManifestsAppliedLog) o;
        return Objects.equals(created, that.created)
                && Objects.equals(dryRun, that.dryRun)
                && Objects.equals(exists, that.exists)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(harborSlug, that.harborSlug)
                && Objects.equals(refused, that.refused)
                && Objects.equals(wouldCreate, that.wouldCreate)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                created,
                dryRun,
                exists,
                harborId,
                harborSlug,
                refused,
                wouldCreate,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ManifestsAppliedLog{"
                + "created="
                + created
                + ", dryRun="
                + dryRun
                + ", exists="
                + exists
                + ", harborId="
                + harborId
                + ", harborSlug="
                + harborSlug
                + ", refused="
                + refused
                + ", wouldCreate="
                + wouldCreate
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManifestsAppliedLog}. */
    public static final class Builder {
        private Integer created;
        private Boolean dryRun;
        private Integer exists;
        private UUID harborId;
        private String harborSlug;
        private Integer refused;
        private Integer wouldCreate;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created} property.
         *
         * @param created the value
         * @return this builder
         */
        public Builder created(Integer created) {
            this.created = created;
            return this;
        }

        /**
         * True when nothing was created, whatever the documents were.
         *
         * @param dryRun the value
         * @return this builder
         */
        public Builder dryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }

        /**
         * The {@code exists} property.
         *
         * @param exists the value
         * @return this builder
         */
        public Builder exists(Integer exists) {
            this.exists = exists;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code harbor_slug} property.
         *
         * @param harborSlug the value
         * @return this builder
         */
        public Builder harborSlug(String harborSlug) {
            this.harborSlug = harborSlug;
            return this;
        }

        /**
         * The {@code refused} property.
         *
         * @param refused the value
         * @return this builder
         */
        public Builder refused(Integer refused) {
            this.refused = refused;
            return this;
        }

        /**
         * The {@code would_create} property.
         *
         * @param wouldCreate the value
         * @return this builder
         */
        public Builder wouldCreate(Integer wouldCreate) {
            this.wouldCreate = wouldCreate;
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
         * The {@code ManifestsAppliedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManifestsAppliedLog build() {
            Utils.checkRequired(created, "created");
            Utils.checkRequired(dryRun, "dry_run");
            Utils.checkRequired(exists, "exists");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(harborSlug, "harbor_slug");
            Utils.checkRequired(refused, "refused");
            Utils.checkRequired(wouldCreate, "would_create");
            return new ManifestsAppliedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManifestsAppliedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManifestsAppliedLog fromJson(String json) {
        return Utils.parse(json, ManifestsAppliedLog.class);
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
