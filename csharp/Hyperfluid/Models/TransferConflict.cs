// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What to do with an object that already exists at the destination.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TransferConflict>))]
public readonly partial record struct TransferConflict(string Value) : IStringEnum<TransferConflict>
{
    /// <summary><c>fail</c></summary>
    public static TransferConflict Fail { get; } = new("fail");

    /// <summary><c>skip</c></summary>
    public static TransferConflict Skip { get; } = new("skip");

    /// <summary><c>overwrite</c></summary>
    public static TransferConflict Overwrite { get; } = new("overwrite");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "fail" or "skip" or "overwrite";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>fail</c></summary>
        public const string Fail = "fail";

        /// <summary><c>skip</c></summary>
        public const string Skip = "skip";

        /// <summary><c>overwrite</c></summary>
        public const string Overwrite = "overwrite";
    }

    static TransferConflict IStringEnum<TransferConflict>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TransferConflict(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
