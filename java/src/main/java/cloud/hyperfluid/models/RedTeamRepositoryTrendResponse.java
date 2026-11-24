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
import java.util.UUID;

/**
 * A repository's history: its tracked runs that stored results, newest first. Ad hoc runs never
 * count (D9).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamRepositoryTrendResponse {
    @JsonProperty("points")
    private List<RedTeamTrendPoint> points;

    @JsonProperty("repository_id")
    private UUID repositoryId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamRepositoryTrendResponse() {}

    private RedTeamRepositoryTrendResponse(Builder builder) {
        this.points = Utils.copyList(builder.points);
        this.repositoryId = builder.repositoryId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamRepositoryTrendResponse}.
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
        builder.points = Utils.mutableList(points);
        builder.repositoryId = repositoryId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code points} property.
     *
     * @return the value, never null
     */
    public List<RedTeamTrendPoint> points() {
        return Utils.required(points, "points");
    }

    /**
     * The {@code repository_id} property.
     *
     * @return the value, never null
     */
    public UUID repositoryId() {
        return Utils.required(repositoryId, "repository_id");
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
        RedTeamRepositoryTrendResponse that = (RedTeamRepositoryTrendResponse) o;
        return Objects.equals(points, that.points)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(points, repositoryId, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamRepositoryTrendResponse{"
                + "points="
                + points
                + ", repositoryId="
                + repositoryId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamRepositoryTrendResponse}. */
    public static final class Builder {
        private List<RedTeamTrendPoint> points;
        private UUID repositoryId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code points} property.
         *
         * @param points the value
         * @return this builder
         */
        public Builder points(List<RedTeamTrendPoint> points) {
            this.points = Utils.mutableList(points);
            return this;
        }

        /**
         * Adds an item to {@code points}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPointsItem(RedTeamTrendPoint item) {
            if (this.points == null) {
                this.points = new ArrayList<>();
            }
            this.points.add(item);
            return this;
        }

        /**
         * The {@code repository_id} property.
         *
         * @param repositoryId the value
         * @return this builder
         */
        public Builder repositoryId(UUID repositoryId) {
            this.repositoryId = repositoryId;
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
         * The {@code RedTeamRepositoryTrendResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamRepositoryTrendResponse build() {
            Utils.checkRequired(points, "points");
            Utils.checkRequired(repositoryId, "repository_id");
            return new RedTeamRepositoryTrendResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamRepositoryTrendResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamRepositoryTrendResponse fromJson(String json) {
        return Utils.parse(json, RedTeamRepositoryTrendResponse.class);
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
