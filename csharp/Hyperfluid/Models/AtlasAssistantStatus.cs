// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AtlasAssistantStatus>))]
public readonly partial record struct AtlasAssistantStatus(string Value) : IStringEnum<AtlasAssistantStatus>
{
    /// <summary><c>answered</c></summary>
    public static AtlasAssistantStatus Answered { get; } = new("answered");

    /// <summary><c>no_sources</c></summary>
    public static AtlasAssistantStatus NoSources { get; } = new("no_sources");

    /// <summary><c>unavailable</c></summary>
    public static AtlasAssistantStatus Unavailable { get; } = new("unavailable");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "answered" or "no_sources" or "unavailable";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>answered</c></summary>
        public const string Answered = "answered";

        /// <summary><c>no_sources</c></summary>
        public const string NoSources = "no_sources";

        /// <summary><c>unavailable</c></summary>
        public const string Unavailable = "unavailable";
    }

    static AtlasAssistantStatus IStringEnum<AtlasAssistantStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AtlasAssistantStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
