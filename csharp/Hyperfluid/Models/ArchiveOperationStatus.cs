// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArchiveOperationStatus>))]
public readonly partial record struct ArchiveOperationStatus(string Value) : IStringEnum<ArchiveOperationStatus>
{
    /// <summary><c>pending</c></summary>
    public static ArchiveOperationStatus Pending { get; } = new("pending");

    /// <summary><c>processing</c></summary>
    public static ArchiveOperationStatus Processing { get; } = new("processing");

    /// <summary><c>completed</c></summary>
    public static ArchiveOperationStatus Completed { get; } = new("completed");

    /// <summary><c>failed</c></summary>
    public static ArchiveOperationStatus Failed { get; } = new("failed");

    /// <summary><c>expired</c></summary>
    public static ArchiveOperationStatus Expired { get; } = new("expired");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending" or "processing" or "completed" or "failed" or "expired";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>processing</c></summary>
        public const string Processing = "processing";

        /// <summary><c>completed</c></summary>
        public const string Completed = "completed";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>expired</c></summary>
        public const string Expired = "expired";
    }

    static ArchiveOperationStatus IStringEnum<ArchiveOperationStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArchiveOperationStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
