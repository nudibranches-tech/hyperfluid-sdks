// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The Spec a new product starts from, written to its repository as the first commit.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SeedFrom>))]
public readonly partial record struct SeedFrom(string Value) : IStringEnum<SeedFrom>
{
    /// <summary><c>empty</c></summary>
    public static SeedFrom Empty { get; } = new("empty");

    /// <summary><c>example</c></summary>
    public static SeedFrom Example { get; } = new("example");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "empty" or "example";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>empty</c></summary>
        public const string Empty = "empty";

        /// <summary><c>example</c></summary>
        public const string Example = "example";
    }

    static SeedFrom IStringEnum<SeedFrom>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SeedFrom(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
