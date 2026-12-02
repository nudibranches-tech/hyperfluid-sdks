// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What happened to one document.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ManifestOutcome>))]
public readonly partial record struct ManifestOutcome(string Value) : IStringEnum<ManifestOutcome>
{
    /// <summary><c>created</c></summary>
    public static ManifestOutcome Created { get; } = new("created");

    /// <summary><c>exists</c></summary>
    public static ManifestOutcome Exists { get; } = new("exists");

    /// <summary><c>would_create</c></summary>
    public static ManifestOutcome WouldCreate { get; } = new("would_create");

    /// <summary><c>refused</c></summary>
    public static ManifestOutcome Refused { get; } = new("refused");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "created" or "exists" or "would_create" or "refused";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>created</c></summary>
        public const string Created = "created";

        /// <summary><c>exists</c></summary>
        public const string Exists = "exists";

        /// <summary><c>would_create</c></summary>
        public const string WouldCreate = "would_create";

        /// <summary><c>refused</c></summary>
        public const string Refused = "refused";
    }

    static ManifestOutcome IStringEnum<ManifestOutcome>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ManifestOutcome(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
