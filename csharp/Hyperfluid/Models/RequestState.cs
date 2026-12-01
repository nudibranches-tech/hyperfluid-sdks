// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RequestState>))]
public readonly partial record struct RequestState(string Value) : IStringEnum<RequestState>
{
    /// <summary><c>pending</c></summary>
    public static RequestState Pending { get; } = new("pending");

    /// <summary><c>partially_approved</c></summary>
    public static RequestState PartiallyApproved { get; } = new("partially_approved");

    /// <summary><c>escalated</c></summary>
    public static RequestState Escalated { get; } = new("escalated");

    /// <summary><c>approved</c></summary>
    public static RequestState Approved { get; } = new("approved");

    /// <summary><c>applied</c></summary>
    public static RequestState Applied { get; } = new("applied");

    /// <summary><c>apply_failed</c></summary>
    public static RequestState ApplyFailed { get; } = new("apply_failed");

    /// <summary><c>closed</c></summary>
    public static RequestState Closed { get; } = new("closed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "pending"
                or "partially_approved"
                or "escalated"
                or "approved"
                or "applied"
                or "apply_failed"
                or "closed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>partially_approved</c></summary>
        public const string PartiallyApproved = "partially_approved";

        /// <summary><c>escalated</c></summary>
        public const string Escalated = "escalated";

        /// <summary><c>approved</c></summary>
        public const string Approved = "approved";

        /// <summary><c>applied</c></summary>
        public const string Applied = "applied";

        /// <summary><c>apply_failed</c></summary>
        public const string ApplyFailed = "apply_failed";

        /// <summary><c>closed</c></summary>
        public const string Closed = "closed";
    }

    static RequestState IStringEnum<RequestState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RequestState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
