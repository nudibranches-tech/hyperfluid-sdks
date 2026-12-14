// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NoteSource>))]
public readonly partial record struct NoteSource(string Value) : IStringEnum<NoteSource>
{
    /// <summary><c>ai</c></summary>
    public static NoteSource Ai { get; } = new("ai");

    /// <summary><c>human</c></summary>
    public static NoteSource Human { get; } = new("human");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ai" or "human";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ai</c></summary>
        public const string Ai = "ai";

        /// <summary><c>human</c></summary>
        public const string Human = "human";
    }

    static NoteSource IStringEnum<NoteSource>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NoteSource(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
