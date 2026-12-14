// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of an environment's volume list. A closed vocabulary: the
/// repository maps each variant to a fixed <c>ORDER BY</c> fragment, so caller
/// input never reaches the SQL.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeSort>))]
public readonly partial record struct VolumeSort(string Value) : IStringEnum<VolumeSort>
{
    /// <summary><c>name</c></summary>
    public static VolumeSort Name { get; } = new("name");

    /// <summary><c>size_gib</c></summary>
    public static VolumeSort SizeGib { get; } = new("size_gib");

    /// <summary><c>phase</c></summary>
    public static VolumeSort Phase { get; } = new("phase");

    /// <summary><c>created_at</c></summary>
    public static VolumeSort CreatedAt { get; } = new("created_at");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "name" or "size_gib" or "phase" or "created_at";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>name</c></summary>
        public const string Name = "name";

        /// <summary><c>size_gib</c></summary>
        public const string SizeGib = "size_gib";

        /// <summary><c>phase</c></summary>
        public const string Phase = "phase";

        /// <summary><c>created_at</c></summary>
        public const string CreatedAt = "created_at";
    }

    static VolumeSort IStringEnum<VolumeSort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeSort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
