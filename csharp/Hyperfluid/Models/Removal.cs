// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What removing a resource from the Spec does to what the platform made of it, by its kind's
/// decommission semantics: an attached resource is only detached (never deleted, it is the
/// organization's), a key is revoked, anything else is kept, detached, until "Delete data".
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Removal>))]
public readonly partial record struct Removal(string Value) : IStringEnum<Removal>
{
    /// <summary><c>detach</c></summary>
    public static Removal Detach { get; } = new("detach");

    /// <summary><c>revoke</c></summary>
    public static Removal Revoke { get; } = new("revoke");

    /// <summary><c>retain</c></summary>
    public static Removal Retain { get; } = new("retain");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "detach" or "revoke" or "retain";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>detach</c></summary>
        public const string Detach = "detach";

        /// <summary><c>revoke</c></summary>
        public const string Revoke = "revoke";

        /// <summary><c>retain</c></summary>
        public const string Retain = "retain";
    }

    static Removal IStringEnum<Removal>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Removal(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
