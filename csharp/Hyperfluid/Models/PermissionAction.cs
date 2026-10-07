// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The standing permission policy for a tool, as opencode evaluates it before
/// each invocation. <c>ask</c> prompts the user (surfaced as a <c>PendingPermission</c>),
/// <c>allow</c> runs silently, <c>deny</c> blocks the call outright.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PermissionAction>))]
public readonly partial record struct PermissionAction(string Value) : IStringEnum<PermissionAction>
{
    /// <summary><c>ask</c></summary>
    public static PermissionAction Ask { get; } = new("ask");

    /// <summary><c>allow</c></summary>
    public static PermissionAction Allow { get; } = new("allow");

    /// <summary><c>deny</c></summary>
    public static PermissionAction Deny { get; } = new("deny");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ask" or "allow" or "deny";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ask</c></summary>
        public const string Ask = "ask";

        /// <summary><c>allow</c></summary>
        public const string Allow = "allow";

        /// <summary><c>deny</c></summary>
        public const string Deny = "deny";
    }

    static PermissionAction IStringEnum<PermissionAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PermissionAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
