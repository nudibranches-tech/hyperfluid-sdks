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
 * Who agrees when a rule fires.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = Approver.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Approver.Group.class, name = "group"),
    @JsonSubTypes.Type(value = Approver.AppOwner.class, name = "app_owner"),
    @JsonSubTypes.Type(value = Approver.CatalogAdmins.class, name = "catalog_admins")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class Approver {

    private Approver() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code group} variant.
     *
     * @return whether it is
     */
    public final boolean isGroup() {
        return this instanceof Group;
    }

    /**
     * This value as the {@code group} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Group asGroup() {
        if (this instanceof Group) {
            return (Group) this;
        }
        throw new IllegalStateException("not the group variant: " + type());
    }

    /**
     * Whether this is the {@code app_owner} variant.
     *
     * @return whether it is
     */
    public final boolean isAppOwner() {
        return this instanceof AppOwner;
    }

    /**
     * This value as the {@code app_owner} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AppOwner asAppOwner() {
        if (this instanceof AppOwner) {
            return (AppOwner) this;
        }
        throw new IllegalStateException("not the app_owner variant: " + type());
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
         * Visits the {@code group} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitGroup(ApproverGroupVariant value);

        /**
         * Visits the {@code app_owner} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAppOwner(ApproverAppOwnerVariant value);

        /**
         * Visits the {@code catalog_admins} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCatalogAdmins(ApproverCatalogAdminsVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown Approver variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code Approver}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Approver fromJson(String json) {
        return Utils.parse(json, Approver.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code group} variant. */
    @JsonTypeName("group")
    public static final class Group extends Approver {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ApproverGroupVariant data;

        private Group() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Group(ApproverGroupVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Group of(ApproverGroupVariant data) {
            return new Group(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "group";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ApproverGroupVariant data() {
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
            Group that = (Group) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Group{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitGroup(data);
        }
    }

    /** The {@code app_owner} variant. */
    @JsonTypeName("app_owner")
    public static final class AppOwner extends Approver {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ApproverAppOwnerVariant data;

        private AppOwner() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AppOwner(ApproverAppOwnerVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AppOwner of(ApproverAppOwnerVariant data) {
            return new AppOwner(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "app_owner";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ApproverAppOwnerVariant data() {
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
            AppOwner that = (AppOwner) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AppOwner{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAppOwner(data);
        }
    }

    /** The {@code catalog_admins} variant. */
    @JsonTypeName("catalog_admins")
    public static final class CatalogAdmins extends Approver {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ApproverCatalogAdminsVariant data;

        private CatalogAdmins() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CatalogAdmins(ApproverCatalogAdminsVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CatalogAdmins of(ApproverCatalogAdminsVariant data) {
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
        public ApproverCatalogAdminsVariant data() {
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

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends Approver {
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
