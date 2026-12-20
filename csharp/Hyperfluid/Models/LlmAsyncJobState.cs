// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// State of a job (section 4).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LlmAsyncJobState>))]
public readonly partial record struct LlmAsyncJobState(string Value) : IStringEnum<LlmAsyncJobState>
{
    /// <summary><c>validating</c></summary>
    public static LlmAsyncJobState Validating { get; } = new("validating");

    /// <summary><c>queued</c></summary>
    public static LlmAsyncJobState Queued { get; } = new("queued");

    /// <summary><c>in_progress</c></summary>
    public static LlmAsyncJobState InProgress { get; } = new("in_progress");

    /// <summary><c>finalizing</c></summary>
    public static LlmAsyncJobState Finalizing { get; } = new("finalizing");

    /// <summary><c>completed</c></summary>
    public static LlmAsyncJobState Completed { get; } = new("completed");

    /// <summary><c>failed</c></summary>
    public static LlmAsyncJobState Failed { get; } = new("failed");

    /// <summary><c>cancelling</c></summary>
    public static LlmAsyncJobState Cancelling { get; } = new("cancelling");

    /// <summary><c>cancelled</c></summary>
    public static LlmAsyncJobState Cancelled { get; } = new("cancelled");

    /// <summary><c>expired</c></summary>
    public static LlmAsyncJobState Expired { get; } = new("expired");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "validating"
                or "queued"
                or "in_progress"
                or "finalizing"
                or "completed"
                or "failed"
                or "cancelling"
                or "cancelled"
                or "expired";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>validating</c></summary>
        public const string Validating = "validating";

        /// <summary><c>queued</c></summary>
        public const string Queued = "queued";

        /// <summary><c>in_progress</c></summary>
        public const string InProgress = "in_progress";

        /// <summary><c>finalizing</c></summary>
        public const string Finalizing = "finalizing";

        /// <summary><c>completed</c></summary>
        public const string Completed = "completed";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>cancelling</c></summary>
        public const string Cancelling = "cancelling";

        /// <summary><c>cancelled</c></summary>
        public const string Cancelled = "cancelled";

        /// <summary><c>expired</c></summary>
        public const string Expired = "expired";
    }

    static LlmAsyncJobState IStringEnum<LlmAsyncJobState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LlmAsyncJobState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
