// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The three built-in role bundles. They are seeded as ordinary editable rows in
/// <c>roles</c> (<c>is_system = true</c>); the ranking here is used **only** to compute the
/// *initial* bundle contents at seed time (a higher tier inherits everything the
/// tiers below it get by default). Enforcement never compares these literals.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SystemRole>))]
public readonly partial record struct SystemRole(string Value) : IStringEnum<SystemRole>
{
    /// <summary><c>viewer</c></summary>
    public static SystemRole Viewer { get; } = new("viewer");

    /// <summary><c>editor</c></summary>
    public static SystemRole Editor { get; } = new("editor");

    /// <summary><c>owner</c></summary>
    public static SystemRole Owner { get; } = new("owner");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "viewer" or "editor" or "owner";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>viewer</c></summary>
        public const string Viewer = "viewer";

        /// <summary><c>editor</c></summary>
        public const string Editor = "editor";

        /// <summary><c>owner</c></summary>
        public const string Owner = "owner";
    }

    static SystemRole IStringEnum<SystemRole>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SystemRole(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
