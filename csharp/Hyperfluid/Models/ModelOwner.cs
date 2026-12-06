// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether a model is one of the platform's or one of the organization's own.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ModelOwner>))]
public readonly partial record struct ModelOwner(string Value) : IStringEnum<ModelOwner>
{
    /// <summary><c>shared</c></summary>
    public static ModelOwner Shared { get; } = new("shared");

    /// <summary><c>organization</c></summary>
    public static ModelOwner Organization { get; } = new("organization");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "shared" or "organization";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>shared</c></summary>
        public const string Shared = "shared";

        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";
    }

    static ModelOwner IStringEnum<ModelOwner>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ModelOwner(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
