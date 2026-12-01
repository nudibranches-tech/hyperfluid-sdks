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
 * What a permission request asks for.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = PermissionTarget.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = PermissionTarget.Permission.class, name = "permission"),
    @JsonSubTypes.Type(value = PermissionTarget.Role.class, name = "role")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class PermissionTarget {

    private PermissionTarget() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code permission} variant.
     *
     * @return whether it is
     */
    public final boolean isPermission() {
        return this instanceof Permission;
    }

    /**
     * This value as the {@code permission} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Permission asPermission() {
        if (this instanceof Permission) {
            return (Permission) this;
        }
        throw new IllegalStateException("not the permission variant: " + type());
    }

    /**
     * Whether this is the {@code role} variant.
     *
     * @return whether it is
     */
    public final boolean isRole() {
        return this instanceof Role;
    }

    /**
     * This value as the {@code role} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Role asRole() {
        if (this instanceof Role) {
            return (Role) this;
        }
        throw new IllegalStateException("not the role variant: " + type());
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
         * Visits the {@code permission} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPermission(PermissionTargetPermissionVariant value);

        /**
         * Visits the {@code role} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRole(PermissionTargetRoleVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown PermissionTarget variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code PermissionTarget}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PermissionTarget fromJson(String json) {
        return Utils.parse(json, PermissionTarget.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code permission} variant. */
    @JsonTypeName("permission")
    public static final class Permission extends PermissionTarget {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PermissionTargetPermissionVariant data;

        private Permission() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Permission(PermissionTargetPermissionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Permission of(PermissionTargetPermissionVariant data) {
            return new Permission(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "permission";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PermissionTargetPermissionVariant data() {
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
            Permission that = (Permission) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Permission{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPermission(data);
        }
    }

    /** The {@code role} variant. */
    @JsonTypeName("role")
    public static final class Role extends PermissionTarget {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PermissionTargetRoleVariant data;

        private Role() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Role(PermissionTargetRoleVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Role of(PermissionTargetRoleVariant data) {
            return new Role(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "role";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PermissionTargetRoleVariant data() {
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
            Role that = (Role) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Role{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRole(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends PermissionTarget {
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
