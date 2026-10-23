// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>orgs</c> operations, as <see cref="IHyperfluidClient.Orgs"/> exposes them; mock it in tests.</summary>
public interface IOrgsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOrgsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>data_docks</c> operations.</summary>
    IOrgsDataDocksApi DataDocks { get; }
}

/// <summary>The <c>orgs</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOrgsApiWithRawResponse
{
    /// <summary>The <c>data_docks</c> operations, returning the status and headers of the response with its body.</summary>
    IOrgsDataDocksApiWithRawResponse DataDocks { get; }
}

/// <summary>The <c>orgs</c> operations. Get it from <see cref="HyperfluidClient.Orgs"/>.</summary>
public sealed partial class OrgsApi : IOrgsApi
{
    internal OrgsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        DataDocks = new(transport);
    }

    /// <inheritdoc cref="IOrgsApi.WithRawResponse"/>
    public OrgsApiWithRawResponse WithRawResponse { get; }

    IOrgsApiWithRawResponse IOrgsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IOrgsApi.DataDocks"/>
    public OrgsDataDocksApi DataDocks { get; }

    IOrgsDataDocksApi IOrgsApi.DataDocks => DataDocks;
}

/// <summary>The <c>orgs</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OrgsApiWithRawResponse : IOrgsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OrgsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        DataDocks = new(transport);
    }

    /// <inheritdoc cref="IOrgsApiWithRawResponse.DataDocks"/>
    public OrgsDataDocksApiWithRawResponse DataDocks { get; }

    IOrgsDataDocksApiWithRawResponse IOrgsApiWithRawResponse.DataDocks => DataDocks;
}
