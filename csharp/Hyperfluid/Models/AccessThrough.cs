// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How the principal holds the access.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AccessThrough>))]
public readonly partial record struct AccessThrough(string Value) : IStringEnum<AccessThrough>
{
    /// <summary><c>org_role</c></summary>
    public static AccessThrough OrgRole { get; } = new("org_role");

    /// <summary><c>role_binding</c></summary>
    public static AccessThrough RoleBinding { get; } = new("role_binding");

    /// <summary><c>direct</c></summary>
    public static AccessThrough Direct { get; } = new("direct");

    /// <summary><c>group</c></summary>
    public static AccessThrough Group { get; } = new("group");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "org_role" or "role_binding" or "direct" or "group";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>org_role</c></summary>
        public const string OrgRole = "org_role";

        /// <summary><c>role_binding</c></summary>
        public const string RoleBinding = "role_binding";

        /// <summary><c>direct</c></summary>
        public const string Direct = "direct";

        /// <summary><c>group</c></summary>
        public const string Group = "group";
    }

    static AccessThrough IStringEnum<AccessThrough>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AccessThrough(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
