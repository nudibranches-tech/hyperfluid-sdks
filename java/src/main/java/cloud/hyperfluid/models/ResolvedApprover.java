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
 * Who may give an approval, concretely.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = ResolvedApprover.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = ResolvedApprover.Team.class, name = "team"),
    @JsonSubTypes.Type(value = ResolvedApprover.CatalogAdmins.class, name = "catalog_admins"),
    @JsonSubTypes.Type(value = ResolvedApprover.Nobody.class, name = "nobody")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class ResolvedApprover {

    private ResolvedApprover() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code team} variant.
     *
     * @return whether it is
     */
    public final boolean isTeam() {
        return this instanceof Team;
    }

    /**
     * This value as the {@code team} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Team asTeam() {
        if (this instanceof Team) {
            return (Team) this;
        }
        throw new IllegalStateException("not the team variant: " + type());
    }

    /**
     * Whether this is the {@code catalog_admins} variant.
     *
     * @return whether it is
     */
    public final boolean isCatalogAdmins() {
        return this instanceof CatalogAdmins;
    }

    /**
     * This value as the {@code catalog_admins} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CatalogAdmins asCatalogAdmins() {
        if (this instanceof CatalogAdmins) {
            return (CatalogAdmins) this;
        }
        throw new IllegalStateException("not the catalog_admins variant: " + type());
    }

    /**
     * Whether this is the {@code nobody} variant.
     *
     * @return whether it is
     */
    public final boolean isNobody() {
        return this instanceof Nobody;
    }

    /**
     * This value as the {@code nobody} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Nobody asNobody() {
        if (this instanceof Nobody) {
            return (Nobody) this;
        }
        throw new IllegalStateException("not the nobody variant: " + type());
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
        throw new IllegalStateException("not a known variant: " + type());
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
         * Visits the {@code team} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitTeam(ResolvedApproverTeamVariant value);

        /**
         * Visits the {@code catalog_admins} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCatalogAdmins(ResolvedApproverCatalogAdminsVariant value);

        /**
         * Visits the {@code nobody} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitNobody(ResolvedApproverNobodyVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown ResolvedApprover variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code ResolvedApprover}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResolvedApprover fromJson(String json) {
        return Utils.parse(json, ResolvedApprover.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code team} variant. */
    @JsonTypeName("team")
    public static final class Team extends ResolvedApprover {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ResolvedApproverTeamVariant data;

        private Team() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Team(ResolvedApproverTeamVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Team of(ResolvedApproverTeamVariant data) {
            return new Team(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "team";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ResolvedApproverTeamVariant data() {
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
            Team that = (Team) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Team{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitTeam(data);
        }
    }

    /** The {@code catalog_admins} variant. */
    @JsonTypeName("catalog_admins")
    public static final class CatalogAdmins extends ResolvedApprover {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ResolvedApproverCatalogAdminsVariant data;

        private CatalogAdmins() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CatalogAdmins(ResolvedApproverCatalogAdminsVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CatalogAdmins of(ResolvedApproverCatalogAdminsVariant data) {
            return new CatalogAdmins(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "catalog_admins";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ResolvedApproverCatalogAdminsVariant data() {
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
            CatalogAdmins that = (CatalogAdmins) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CatalogAdmins{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCatalogAdmins(data);
        }
    }

    /** The {@code nobody} variant. */
    @JsonTypeName("nobody")
    public static final class Nobody extends ResolvedApprover {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ResolvedApproverNobodyVariant data;

        private Nobody() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Nobody(ResolvedApproverNobodyVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Nobody of(ResolvedApproverNobodyVariant data) {
            return new Nobody(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "nobody";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ResolvedApproverNobodyVariant data() {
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
            Nobody that = (Nobody) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Nobody{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitNobody(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends ResolvedApprover {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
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
