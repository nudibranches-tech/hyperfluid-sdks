// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The column the resource list can be ordered by. The repository maps each
/// variant to a fixed <c>ORDER BY</c> fragment, so caller input never reaches the
/// SQL. No <c>sort</c> keeps the default: name, case-insensitively, then kind and id.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ResourceSort>))]
public readonly partial record struct ResourceSort(string Value) : IStringEnum<ResourceSort>
{
    /// <summary><c>name</c></summary>
    public static ResourceSort Name { get; } = new("name");

    /// <summary><c>kind</c></summary>
    public static ResourceSort Kind { get; } = new("kind");

    /// <summary><c>status</c></summary>
    public static ResourceSort Status { get; } = new("status");

    /// <summary><c>created_at</c></summary>
    public static ResourceSort CreatedAt { get; } = new("created_at");

    /// <summary><c>updated_at</c></summary>
    public static ResourceSort UpdatedAt { get; } = new("updated_at");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "name" or "kind" or "status" or "created_at" or "updated_at";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>name</c></summary>
        public const string Name = "name";

        /// <summary><c>kind</c></summary>
        public const string Kind = "kind";

        /// <summary><c>status</c></summary>
        public const string Status = "status";

        /// <summary><c>created_at</c></summary>
        public const string CreatedAt = "created_at";

        /// <summary><c>updated_at</c></summary>
        public const string UpdatedAt = "updated_at";
    }

    static ResourceSort IStringEnum<ResourceSort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ResourceSort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
