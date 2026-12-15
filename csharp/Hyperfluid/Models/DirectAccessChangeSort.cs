// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of the changes of access made outside a request. No <c>sort</c>
/// keeps the default order, newest first.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DirectAccessChangeSort>))]
public readonly partial record struct DirectAccessChangeSort(string Value) : IStringEnum<DirectAccessChangeSort>
{
    /// <summary><c>created_at</c></summary>
    public static DirectAccessChangeSort CreatedAt { get; } = new("created_at");

    /// <summary><c>scope_path</c></summary>
    public static DirectAccessChangeSort ScopePath { get; } = new("scope_path");

    /// <summary><c>acknowledged</c></summary>
    public static DirectAccessChangeSort Acknowledged { get; } = new("acknowledged");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "created_at" or "scope_path" or "acknowledged";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>created_at</c></summary>
        public const string CreatedAt = "created_at";

        /// <summary><c>scope_path</c></summary>
        public const string ScopePath = "scope_path";

        /// <summary><c>acknowledged</c></summary>
        public const string Acknowledged = "acknowledged";
    }

    static DirectAccessChangeSort IStringEnum<DirectAccessChangeSort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DirectAccessChangeSort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
