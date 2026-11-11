// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether a managed extension should exist in the database.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ExtensionEnsure>))]
public readonly partial record struct ExtensionEnsure(string Value) : IStringEnum<ExtensionEnsure>
{
    /// <summary><c>present</c></summary>
    public static ExtensionEnsure Present { get; } = new("present");

    /// <summary><c>absent</c></summary>
    public static ExtensionEnsure Absent { get; } = new("absent");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "present" or "absent";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>present</c></summary>
        public const string Present = "present";

        /// <summary><c>absent</c></summary>
        public const string Absent = "absent";
    }

    static ExtensionEnsure IStringEnum<ExtensionEnsure>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ExtensionEnsure(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
