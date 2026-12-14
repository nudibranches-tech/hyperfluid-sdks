// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AssistantStateKind>))]
public readonly partial record struct AssistantStateKind(string Value) : IStringEnum<AssistantStateKind>
{
    /// <summary><c>not_asked</c></summary>
    public static AssistantStateKind NotAsked { get; } = new("not_asked");

    /// <summary><c>waiting_crawl</c></summary>
    public static AssistantStateKind WaitingCrawl { get; } = new("waiting_crawl");

    /// <summary><c>reading</c></summary>
    public static AssistantStateKind Reading { get; } = new("reading");

    /// <summary><c>done</c></summary>
    public static AssistantStateKind Done { get; } = new("done");

    /// <summary><c>failed</c></summary>
    public static AssistantStateKind Failed { get; } = new("failed");

    /// <summary><c>stopped</c></summary>
    public static AssistantStateKind Stopped { get; } = new("stopped");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "not_asked" or "waiting_crawl" or "reading" or "done" or "failed" or "stopped";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>not_asked</c></summary>
        public const string NotAsked = "not_asked";

        /// <summary><c>waiting_crawl</c></summary>
        public const string WaitingCrawl = "waiting_crawl";

        /// <summary><c>reading</c></summary>
        public const string Reading = "reading";

        /// <summary><c>done</c></summary>
        public const string Done = "done";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>stopped</c></summary>
        public const string Stopped = "stopped";
    }

    static AssistantStateKind IStringEnum<AssistantStateKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AssistantStateKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
