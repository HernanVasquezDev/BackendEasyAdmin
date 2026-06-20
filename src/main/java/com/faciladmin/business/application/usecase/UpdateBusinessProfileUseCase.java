package com.faciladmin.business.application.usecase;

import com.faciladmin.business.application.dto.BusinessProfileDto;
import com.faciladmin.business.application.dto.UpdateBusinessProfileCommand;
import com.faciladmin.shared.usecase.UseCase;

public interface UpdateBusinessProfileUseCase extends UseCase<UpdateBusinessProfileCommand, BusinessProfileDto> {
}
