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
 * Rename or move a file or folder, inside one clone or between two.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MoveWorkstationPathRequest {
    @JsonProperty("from")
    private String from;

    @JsonProperty("overwrite")
    private Boolean overwrite;

    @JsonProperty("repo")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> repo = JsonField.missing();

    @JsonProperty("to")
    private String to;

    @JsonProperty("to_repo")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> toRepo = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MoveWorkstationPathRequest() {}

    private MoveWorkstationPathRequest(Builder builder) {
        this.from = builder.from;
        this.overwrite = builder.overwrite;
        this.repo = builder.repo;
        this.to = builder.to;
        this.toRepo = builder.toRepo;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MoveWorkstationPathRequest}.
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
        builder.from = from;
        builder.overwrite = overwrite;
        builder.repo = repo;
        builder.to = to;
        builder.toRepo = toRepo;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Repo-relative path of the entry to move.
     *
     * @return the value, never null
     */
    public String from() {
        return Utils.required(from, "from");
    }

    /**
     * Replace <code>to</code> when it is a file and <code>from</code> is a file too. Otherwise
     * anything already at <code>to</code> is a 409.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> overwrite() {
        return Optional.ofNullable(overwrite);
    }

    /**
     * Clone directory <code>from</code> is relative to. Absent = the primary repository.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> repo() {
        return repo.asOptional();
    }

    /**
     * Repo-relative path it should have afterwards (its new name included).
     *
     * @return the value, never null
     */
    public String to() {
        return Utils.required(to, "to");
    }

    /**
     * Clone directory <code>to</code> is relative to. Absent = the same clone as <code>from</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> toRepo() {
        return toRepo.asOptional();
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
        MoveWorkstationPathRequest that = (MoveWorkstationPathRequest) o;
        return Objects.equals(from, that.from)
                && Objects.equals(overwrite, that.overwrite)
                && Objects.equals(repo, that.repo)
                && Objects.equals(to, that.to)
                && Objects.equals(toRepo, that.toRepo)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, overwrite, repo, to, toRepo, additionalProperties);
    }

    @Override
    public String toString() {
        return "MoveWorkstationPathRequest{"
                + "from="
                + from
                + ", overwrite="
                + overwrite
                + ", repo="
                + repo
                + ", to="
                + to
                + ", toRepo="
                + toRepo
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MoveWorkstationPathRequest}. */
    public static final class Builder {
        private String from;
        private Boolean overwrite;
        private JsonField<String> repo = JsonField.missing();
        private String to;
        private JsonField<String> toRepo = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Repo-relative path of the entry to move.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * Replace <code>to</code> when it is a file and <code>from</code> is a file too. Otherwise
         * anything already at <code>to</code> is a 409.
         *
         * @param overwrite the value
         * @return this builder
         */
        public Builder overwrite(Boolean overwrite) {
            this.overwrite = overwrite;
            return this;
        }

        /**
         * Clone directory <code>from</code> is relative to. Absent = the primary repository.
         *
         * @param repo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repo(String repo) {
            this.repo = JsonField.ofNullable(repo);
            return this;
        }

        /**
         * Repo-relative path it should have afterwards (its new name included).
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(String to) {
            this.to = to;
            return this;
        }

        /**
         * Clone directory <code>to</code> is relative to. Absent = the same clone as <code>from
         * </code>.
         *
         * @param toRepo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder toRepo(String toRepo) {
            this.toRepo = JsonField.ofNullable(toRepo);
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
         * The {@code MoveWorkstationPathRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MoveWorkstationPathRequest build() {
            Utils.checkRequired(from, "from");
            Utils.checkRequired(to, "to");
            return new MoveWorkstationPathRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code MoveWorkstationPathRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MoveWorkstationPathRequest fromJson(String json) {
        return Utils.parse(json, MoveWorkstationPathRequest.class);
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
