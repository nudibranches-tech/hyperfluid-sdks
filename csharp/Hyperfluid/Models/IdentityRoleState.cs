// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where the caller's database role stands.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<IdentityRoleState>))]
public readonly partial record struct IdentityRoleState(string Value) : IStringEnum<IdentityRoleState>
{
    /// <summary><c>not_enrolled</c></summary>
    public static IdentityRoleState NotEnrolled { get; } = new("not_enrolled");

    /// <summary><c>pending</c></summary>
    public static IdentityRoleState Pending { get; } = new("pending");

    /// <summary><c>ready</c></summary>
    public static IdentityRoleState Ready { get; } = new("ready");

    /// <summary><c>conflict</c></summary>
    public static IdentityRoleState Conflict { get; } = new("conflict");

    /// <summary><c>disabled</c></summary>
    public static IdentityRoleState Disabled { get; } = new("disabled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "not_enrolled" or "pending" or "ready" or "conflict" or "disabled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>not_enrolled</c></summary>
        public const string NotEnrolled = "not_enrolled";

        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>ready</c></summary>
        public const string Ready = "ready";

        /// <summary><c>conflict</c></summary>
        public const string Conflict = "conflict";

        /// <summary><c>disabled</c></summary>
        public const string Disabled = "disabled";
    }

    static IdentityRoleState IStringEnum<IdentityRoleState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator IdentityRoleState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
