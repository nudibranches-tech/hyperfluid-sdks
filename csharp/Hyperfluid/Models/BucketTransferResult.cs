// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How far a copy or a move of objects is.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BucketTransferResult>))]
public readonly partial record struct BucketTransferResult(string Value) : IStringEnum<BucketTransferResult>
{
    /// <summary><c>requested</c></summary>
    public static BucketTransferResult Requested { get; } = new("requested");

    /// <summary><c>completed</c></summary>
    public static BucketTransferResult Completed { get; } = new("completed");

    /// <summary><c>failed</c></summary>
    public static BucketTransferResult Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "requested" or "completed" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>requested</c></summary>
        public const string Requested = "requested";

        /// <summary><c>completed</c></summary>
        public const string Completed = "completed";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static BucketTransferResult IStringEnum<BucketTransferResult>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BucketTransferResult(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
