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
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Where the runner scale set registers on GitHub.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = GithubRunnerScope.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = GithubRunnerScope.Org.class, name = "org"),
    @JsonSubTypes.Type(value = GithubRunnerScope.Repo.class, name = "repo")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class GithubRunnerScope {

    private GithubRunnerScope() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code org} variant.
     *
     * @return whether it is
     */
    public final boolean isOrg() {
        return this instanceof Org;
    }

    /**
     * This value as the {@code org} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Org asOrg() {
        if (this instanceof Org) {
            return (Org) this;
        }
        throw new IllegalStateException("not the org variant: " + kind());
    }

    /**
     * Whether this is the {@code repo} variant.
     *
     * @return whether it is
     */
    public final boolean isRepo() {
        return this instanceof Repo;
    }

    /**
     * This value as the {@code repo} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Repo asRepo() {
        if (this instanceof Repo) {
            return (Repo) this;
        }
        throw new IllegalStateException("not the repo variant: " + kind());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + kind());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code org} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitOrg(GithubRunnerScopeOrgVariant value);

        /**
         * Visits the {@code repo} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRepo(GithubRunnerScopeRepoVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown GithubRunnerScope variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code GithubRunnerScope}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GithubRunnerScope fromJson(String json) {
        return Utils.parse(json, GithubRunnerScope.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code org} variant. */
    @JsonTypeName("org")
    public static final class Org extends GithubRunnerScope {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private GithubRunnerScopeOrgVariant data;

        private Org() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Org(GithubRunnerScopeOrgVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Org of(GithubRunnerScopeOrgVariant data) {
            return new Org(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "org";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public GithubRunnerScopeOrgVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Org that = (Org) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Org{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitOrg(data);
        }
    }

    /** The {@code repo} variant. */
    @JsonTypeName("repo")
    public static final class Repo extends GithubRunnerScope {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private GithubRunnerScopeRepoVariant data;

        private Repo() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Repo(GithubRunnerScopeRepoVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Repo of(GithubRunnerScopeRepoVariant data) {
            return new Repo(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "repo";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public GithubRunnerScopeRepoVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Repo that = (Repo) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Repo{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRepo(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends GithubRunnerScope {
        @JsonProperty("kind")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("kind")
        public String kind() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
