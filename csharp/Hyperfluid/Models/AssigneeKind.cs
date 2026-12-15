// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AssigneeKind>))]
public readonly partial record struct AssigneeKind(string Value) : IStringEnum<AssigneeKind>
{
    /// <summary><c>user</c></summary>
    public static AssigneeKind User { get; } = new("user");

    /// <summary><c>group</c></summary>
    public static AssigneeKind Group { get; } = new("group");

    /// <summary><c>product_role</c></summary>
    public static AssigneeKind ProductRole { get; } = new("product_role");

    /// <summary><c>ai</c></summary>
    public static AssigneeKind Ai { get; } = new("ai");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "user" or "group" or "product_role" or "ai";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>user</c></summary>
        public const string User = "user";

        /// <summary><c>group</c></summary>
        public const string Group = "group";

        /// <summary><c>product_role</c></summary>
        public const string ProductRole = "product_role";

        /// <summary><c>ai</c></summary>
        public const string Ai = "ai";
    }

    static AssigneeKind IStringEnum<AssigneeKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AssigneeKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
